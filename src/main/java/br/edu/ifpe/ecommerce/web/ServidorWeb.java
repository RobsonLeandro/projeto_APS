package br.edu.ifpe.ecommerce.web;
import br.edu.ifpe.ecommerce.exception.RegraNegocioException;
import br.edu.ifpe.ecommerce.facade.EcommerceFacade;
import br.edu.ifpe.ecommerce.model.*;
import com.sun.net.httpserver.*;
import java.io.*; import java.math.BigDecimal; import java.net.*; import java.nio.charset.StandardCharsets; import java.util.*; import java.util.concurrent.ConcurrentHashMap; import java.util.stream.*;

/** Camada de apresentação web: servidor HTTP do JDK, API JSON fina e arquivos estáticos. Toda regra de negócio fica na Facade. */
public class ServidorWeb{
 private final HttpServer http; private final EcommerceFacade f=new EcommerceFacade();
 private final Map<String,Usuario> sessoes=new ConcurrentHashMap<>();
 public ServidorWeb(int porta)throws IOException{http=HttpServer.create(new InetSocketAddress(porta),0);http.createContext("/",this::tratar);}
 public void iniciar(){http.start();}

 private void tratar(HttpExchange ex)throws IOException{
  String path=ex.getRequestURI().getPath(),m=ex.getRequestMethod();
  try{
   if(path.startsWith("/api/")){api(ex,m,path);}else estatico(ex,path);
  }catch(RegraNegocioException e){enviar(ex,400,Json.mapa("erro",e.getMessage()));}
  catch(NumberFormatException e){enviar(ex,400,Json.mapa("erro","Valor numérico inválido."));}
  catch(Exception e){e.printStackTrace();enviar(ex,500,Json.mapa("erro","Erro interno: "+e.getMessage()));}
  finally{ex.close();}
 }

 // ---------- API ----------
 private void api(HttpExchange ex,String m,String path)throws IOException{
  Map<String,String> q=m.equals("POST")?formulario(ex):Map.of();
  Usuario u=usuario(ex);
  switch(m+" "+path){
   case "POST /api/login"->{Usuario x=f.autenticar(q.get("login"),q.get("senha"));entrar(ex,x);}
   case "POST /api/cadastro"->{Cliente c=f.cadastrarCliente(q.get("login"),q.get("nome"),q.get("senha"),q.get("endereco"));entrar(ex,c);}
   case "POST /api/logout"->{cookie(ex,"sid","",0);String s=sid(ex);if(s!=null)sessoes.remove(s);enviar(ex,200,Json.mapa("ok",true));}
   case "GET /api/me"->enviar(ex,200,u==null?Json.mapa("usuario",null):Json.mapa("usuario",perfil(u)));
   case "GET /api/categorias"->enviar(ex,200,f.listarCategorias().stream().map(c->Json.mapa("id",c.getId(),"nome",c.getNome())).toList());
   case "GET /api/produtos"->enviar(ex,200,vitrine());
   case "GET /api/carrinho"->enviar(ex,200,carrinho(exigir(u,false).getId()));
   case "POST /api/carrinho/adicionar"->{Long id=exigir(u,false).getId();f.adicionarItem(id,Long.parseLong(q.get("variacaoId")),Integer.parseInt(q.getOrDefault("quantidade","1")));enviar(ex,200,carrinho(id));}
   case "POST /api/carrinho/remover"->{Long id=exigir(u,false).getId();f.removerItemCarrinho(id,Long.parseLong(q.get("variacaoId")));enviar(ex,200,carrinho(id));}
   case "POST /api/pedidos/finalizar"->{Pedido p=f.finalizarPedido(exigir(u,false).getId());enviar(ex,200,Json.mapa("pedidoId",p.getId(),"valorTotal",p.getValorTotal()));}
   case "GET /api/pedidos"->{Usuario x=exigir(u,null);List<Pedido> ps=x instanceof Funcionario?f.listarPedidos():f.listarPedidosCliente(x.getId());enviar(ex,200,pedidos(ps));}
   case "POST /api/pedidos/pagar"->{Long pid=Long.parseLong(q.get("pedidoId"));Usuario x=exigir(u,false);
     boolean dele=f.listarPedidosCliente(x.getId()).stream().anyMatch(p->p.getId().equals(pid));
     if(!dele)throw new RegraNegocioException("Pedido não encontrado.");
     f.aprovarPagamento(pid,q.getOrDefault("forma","PIX"));enviar(ex,200,Json.mapa("ok",true));}
   case "GET /api/painel"->{exigir(u,true);Dashboard d=f.consultarDashboard();
     enviar(ex,200,Json.mapa("faturamento",d.getFaturamento(),"pedidosNovos",d.getPedidoNovo(),"ticketMedio",d.getTicketMedio(),
      "estoqueBaixo",d.getEstoqueBaixo().stream().map(v->Json.mapa("variacaoId",v.getId(),"produto",nomeProduto(v.getProdutoId()),"cor",v.getCor(),"estoque",v.getEstoque())).toList()));}
   default->enviar(ex,404,Json.mapa("erro","Rota não encontrada."));
  }
 }

 private Map<String,Object> perfil(Usuario u){return Json.mapa("id",u.getId(),"nome",u.getNome(),"login",u.getLogin(),"tipo",u instanceof Funcionario?"FUNCIONARIO":"CLIENTE");}
 private void entrar(HttpExchange ex,Usuario u)throws IOException{String s=UUID.randomUUID().toString();sessoes.put(s,u);cookie(ex,"sid",s,86400);enviar(ex,200,Json.mapa("usuario",perfil(u)));}
 /** funcionario: true = só funcionário; false = só cliente; null = qualquer usuário logado. */
 private Usuario exigir(Usuario u,Boolean funcionario){
  if(u==null)throw new RegraNegocioException("Entre na sua conta para continuar.");
  if(funcionario!=null&&funcionario!=(u instanceof Funcionario))throw new RegraNegocioException(funcionario?"Acesso restrito a funcionários.":"Esta ação é exclusiva de clientes.");
  return u;
 }
 private String nomeProduto(Long id){return f.listarProdutos().stream().filter(p->p.getId().equals(id)).map(Produto::getNome).findFirst().orElse("?");}

 private List<Object> vitrine(){
  Map<Long,String> cats=f.listarCategorias().stream().collect(Collectors.toMap(Categoria::getId,Categoria::getNome));
  List<Variacao> vars=f.listarVariacoes();
  return f.listarProdutos().stream().map(p->(Object)Json.mapa("id",p.getId(),"nome",p.getNome(),"descricao",p.getDescricao(),"foto",p.getFoto(),"preco",p.getPreco(),
    "categoriaId",p.getCategoriaId(),"categoria",cats.get(p.getCategoriaId()),
    "variacoes",vars.stream().filter(v->v.getProdutoId().equals(p.getId())).map(v->Json.mapa("id",v.getId(),"cor",v.getCor(),"tamanho",v.getTamanho(),"estoque",v.getEstoque())).toList())).toList();
 }

 private Map<String,Object> carrinho(Long clienteId){
  Map<Long,Variacao> vars=f.listarVariacoes().stream().collect(Collectors.toMap(Variacao::getId,v->v));
  Map<Long,Produto> prods=f.listarProdutos().stream().collect(Collectors.toMap(Produto::getId,p->p));
  List<Object> itens=new ArrayList<>(); BigDecimal total=BigDecimal.ZERO;
  Optional<Carrinho> c=f.consultarCarrinho(clienteId);
  if(c.isPresent())for(ItemCarrinho i:c.get().getItens()){Variacao v=vars.get(i.getVariacaoId());Produto p=prods.get(v.getProdutoId());BigDecimal sub=p.getPreco().multiply(BigDecimal.valueOf(i.getQuantidade()));total=total.add(sub);
   itens.add(Json.mapa("variacaoId",v.getId(),"produto",p.getNome(),"foto",p.getFoto(),"cor",v.getCor(),"tamanho",v.getTamanho(),"preco",p.getPreco(),"quantidade",i.getQuantidade(),"subtotal",sub));}
  return Json.mapa("itens",itens,"total",total);
 }

 private List<Object> pedidos(List<Pedido> ps){
  Map<Long,Variacao> vars=f.listarVariacoes().stream().collect(Collectors.toMap(Variacao::getId,v->v));
  Map<Long,String> prods=f.listarProdutos().stream().collect(Collectors.toMap(Produto::getId,Produto::getNome));
  Map<Long,String> clientes=f.listarClientes().stream().collect(Collectors.toMap(Cliente::getId,Cliente::getNome));
  Map<Long,String> formas=f.listarPagamentos().stream().collect(Collectors.toMap(Pagamento::getPedidoId,Pagamento::getFormaPagamento));
  return ps.stream().sorted(Comparator.comparing(Pedido::getId).reversed()).map(p->(Object)Json.mapa("id",p.getId(),"cliente",clientes.get(p.getClienteId()),"status",p.getStatus(),"valorTotal",p.getValorTotal(),"data",p.getDataCriacao(),"forma",formas.get(p.getId()),
    "itens",p.getItens().stream().map(i->{Variacao v=vars.get(i.getVariacaoId());return Json.mapa("produto",prods.get(v.getProdutoId()),"cor",v.getCor(),"quantidade",i.getQuantidade(),"precoUnitario",i.getPrecoUnitario());}).toList())).toList();
 }

 // ---------- HTTP utilitários ----------
 private Map<String,String> formulario(HttpExchange ex)throws IOException{
  String corpo=new String(ex.getRequestBody().readAllBytes(),StandardCharsets.UTF_8);Map<String,String> m=new HashMap<>();
  if(corpo.isBlank())return m;
  for(String par:corpo.split("&")){String[] kv=par.split("=",2);m.put(URLDecoder.decode(kv[0],StandardCharsets.UTF_8),kv.length>1?URLDecoder.decode(kv[1],StandardCharsets.UTF_8):"");}
  return m;
 }
 private String sid(HttpExchange ex){String h=ex.getRequestHeaders().getFirst("Cookie");if(h==null)return null;for(String p:h.split(";\\s*"))if(p.startsWith("sid="))return p.substring(4);return null;}
 private Usuario usuario(HttpExchange ex){String s=sid(ex);return s==null?null:sessoes.get(s);}
 private void cookie(HttpExchange ex,String n,String v,int seg){ex.getResponseHeaders().add("Set-Cookie",n+"="+v+"; Path=/; HttpOnly; SameSite=Lax; Max-Age="+seg);}
 private void enviar(HttpExchange ex,int status,Object corpo)throws IOException{
  byte[] b=Json.de(corpo).getBytes(StandardCharsets.UTF_8);ex.getResponseHeaders().set("Content-Type","application/json; charset=utf-8");ex.sendResponseHeaders(status,b.length);ex.getResponseBody().write(b);
 }
 private void estatico(HttpExchange ex,String path)throws IOException{
  if(path.equals("/"))path="/index.html";
  if(path.contains("..")){ex.sendResponseHeaders(400,-1);return;}
  try(InputStream in=ServidorWeb.class.getResourceAsStream("/static"+path)){
   if(in==null){ex.sendResponseHeaders(404,-1);return;}
   byte[] b=in.readAllBytes();String tipo=path.endsWith(".html")?"text/html; charset=utf-8":path.endsWith(".css")?"text/css; charset=utf-8":path.endsWith(".js")?"text/javascript; charset=utf-8":path.endsWith(".svg")?"image/svg+xml":path.endsWith(".png")?"image/png":path.endsWith(".jpg")||path.endsWith(".jpeg")?"image/jpeg":"application/octet-stream";
   ex.getResponseHeaders().set("Content-Type",tipo);ex.sendResponseHeaders(200,b.length);ex.getResponseBody().write(b);
  }
 }
}
