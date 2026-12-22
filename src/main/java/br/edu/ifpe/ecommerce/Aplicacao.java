package br.edu.ifpe.ecommerce;
import br.edu.ifpe.ecommerce.conn.DatabaseInitializer; import br.edu.ifpe.ecommerce.facade.EcommerceFacade; import br.edu.ifpe.ecommerce.model.*; import java.math.*; import java.util.*;
public class Aplicacao{
 private static final Scanner sc=new Scanner(System.in);
 public static void main(String[] args){DatabaseInitializer.initialize();EcommerceFacade f=new EcommerceFacade();System.out.println("=== E-COMMERCE ADS ===");boolean sair=false;while(!sair){menu();try{int op=Integer.parseInt(sc.nextLine());switch(op){
 case 1 -> {System.out.print("Login: ");String l=sc.nextLine();System.out.print("Nome: ");String n=sc.nextLine();System.out.print("Senha: ");String s=sc.nextLine();System.out.print("Endereço: ");String e=sc.nextLine();Cliente c=f.cadastrarCliente(l,n,s,e);System.out.println("Cliente cadastrado. ID: "+c.getId());}
 case 2 -> f.listarClientes().forEach(c->System.out.println(c.getId()+" | "+c.getNome()+" | "+c.getLogin()+" | "+c.getEndereco()));
 case 3 -> f.listarCategorias().forEach(c->System.out.println(c.getId()+" | "+c.getNome()));
 case 4 -> f.listarProdutos().forEach(p->System.out.println(p.getId()+" | "+p.getNome()+" | R$ "+p.getPreco()+" | categoria "+p.getCategoriaId()));
 case 5 -> f.listarVariacoes().forEach(v->System.out.println(v.getId()+" | produto "+v.getProdutoId()+" | "+v.getCor()+" | "+v.getTamanho()+" | estoque "+v.getEstoque()));
 case 6 -> {System.out.print("ID do cliente: ");long c=Long.parseLong(sc.nextLine());System.out.print("ID da variação: ");long v=Long.parseLong(sc.nextLine());System.out.print("Quantidade: ");int q=Integer.parseInt(sc.nextLine());f.adicionarItem(c,v,q);System.out.println("Item adicionado. Total: R$ "+f.calcularCarrinho(c));}
 case 7 -> {System.out.print("ID do cliente: ");long c=Long.parseLong(sc.nextLine());System.out.println("Total do carrinho: R$ "+f.calcularCarrinho(c));}
 case 8 -> {System.out.print("ID do cliente: ");long c=Long.parseLong(sc.nextLine());Pedido p=f.finalizarPedido(c);System.out.println("Pedido criado: "+p.getId()+" | Total R$ "+p.getValorTotal());}
 case 9 -> f.listarPedidos().forEach(p->System.out.println("Pedido "+p.getId()+" | cliente "+p.getClienteId()+" | "+p.getStatus()+" | R$ "+p.getValorTotal()+" | itens "+p.getItens().size()));
 case 10 -> {System.out.print("ID do pedido: ");long p=Long.parseLong(sc.nextLine());System.out.print("Forma de pagamento: ");String forma=sc.nextLine();f.aprovarPagamento(p,forma);System.out.println("Pagamento aprovado.");}
 case 11 -> {Dashboard d=f.consultarDashboard();System.out.println("Faturamento: R$ "+d.getFaturamento());System.out.println("Pedidos novos: "+d.getPedidoNovo());System.out.println("Ticket médio: R$ "+d.getTicketMedio());System.out.println("Variações com estoque baixo: "+d.getEstoqueBaixo().size());}
 case 0 -> sair=true; default -> System.out.println("Opção inválida.");
 }}catch(Exception e){System.out.println("Não foi possível executar: "+e.getMessage());}}
 System.out.println("Encerrado.");}
 private static void menu(){System.out.println("\n1 Cadastrar cliente | 2 Listar clientes | 3 Categorias | 4 Produtos | 5 Variações");System.out.println("6 Adicionar ao carrinho | 7 Consultar total | 8 Finalizar pedido | 9 Listar pedidos");System.out.println("10 Aprovar pagamento | 11 Dashboard | 0 Sair");System.out.print("Opção: ");}
}
