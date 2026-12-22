package br.edu.ifpe.ecommerce.facade;
import br.edu.ifpe.ecommerce.dao.*; import br.edu.ifpe.ecommerce.repository.*; import br.edu.ifpe.ecommerce.service.*; import br.edu.ifpe.ecommerce.model.*; import java.math.*; import java.util.*;
/** Porta de entrada dos casos de uso; coordena serviços, sem concentrar regras de negócio. */
public class EcommerceFacade{
 private final ClienteService clientes; private final CatalogoService catalogo; private final CarrinhoService carrinho; private final PedidoService pedidos; private final PagamentoService pagamentos; private final DashboardService dashboard; private final AutenticacaoService autenticacao;
 public EcommerceFacade(){
  ClienteDao clienteDao=new ClienteDao(); ProdutoDao produtoDao=new ProdutoDao(); CategoriaDao categoriaDao=new CategoriaDao(); VariacaoDao variacaoDao=new VariacaoDao();
  CarrinhoDao carrinhoDao=new CarrinhoDao(); ItemCarrinhoDao itemCarrinhoDao=new ItemCarrinhoDao(); PedidoDao pedidoDao=new PedidoDao(); ItemPedidoDao itemPedidoDao=new ItemPedidoDao(); PagamentoDao pagamentoDao=new PagamentoDao();
  CarrinhoRepository carrinhoRepo=new CarrinhoRepository(carrinhoDao,itemCarrinhoDao); PedidoRepository pedidoRepo=new PedidoRepository(pedidoDao,itemPedidoDao);
  clientes=new ClienteService(clienteDao);catalogo=new CatalogoService(produtoDao,categoriaDao,variacaoDao);
  carrinho=new CarrinhoService(carrinhoDao,itemCarrinhoDao,variacaoDao,produtoDao,carrinhoRepo);
  pedidos=new PedidoService(carrinhoRepo,carrinhoDao,itemCarrinhoDao,pedidoDao,itemPedidoDao,variacaoDao,produtoDao,pedidoRepo);
  pagamentos=new PagamentoService(pagamentoDao,pedidoDao);dashboard=new DashboardService(pedidoDao,variacaoDao);autenticacao=new AutenticacaoService(clienteDao,new FuncionarioDao());
 }
 public Cliente cadastrarCliente(String login,String nome,String senha,String endereco){Cliente c=new Cliente();c.setLogin(login);c.setNome(nome);c.setSenha(senha);c.setEndereco(endereco);return clientes.cadastrar(c);}
 public List<Cliente> listarClientes(){return clientes.listar();}
 public Categoria cadastrarCategoria(String nome){return catalogo.cadastrarCategoria(nome);}
 public Produto cadastrarProduto(String nome,String descricao,String foto,BigDecimal preco,Long categoria){return catalogo.cadastrarProduto(nome,descricao,foto,preco,categoria);}
 public Variacao cadastrarVariacao(Long produto,String cor,String tamanho,int estoque){return catalogo.cadastrarVariacao(produto,cor,tamanho,estoque);}
 public List<Produto> listarProdutos(){return catalogo.listarProdutos();}
 public List<Categoria> listarCategorias(){return catalogo.listarCategorias();}
 public List<Variacao> listarVariacoes(){return catalogo.listarVariacoes();}
 public Carrinho adicionarItem(Long cliente,Long variacao,int qtd){return carrinho.adicionarItem(cliente,variacao,qtd);}
 public BigDecimal calcularCarrinho(Long cliente){return carrinho.calcularTotal(cliente);}
 public Optional<Carrinho> consultarCarrinho(Long cliente){return carrinho.consultar(cliente);}
 public void removerItemCarrinho(Long cliente,Long variacao){carrinho.removerItem(cliente,variacao);}
 public Pedido finalizarPedido(Long cliente){return pedidos.finalizar(cliente);}
 public List<Pedido> listarPedidos(){return pedidos.listar();}
 public List<Pedido> listarPedidosCliente(Long cliente){return pedidos.listarDoCliente(cliente);}
 public Pagamento aprovarPagamento(Long pedido,String forma){return pagamentos.aprovar(pedido,forma);}
 public List<Pagamento> listarPagamentos(){return pagamentos.listar();}
 public Usuario autenticar(String login,String senha){return autenticacao.autenticar(login,senha);}
 public Dashboard consultarDashboard(){return dashboard.calcular();}
}
