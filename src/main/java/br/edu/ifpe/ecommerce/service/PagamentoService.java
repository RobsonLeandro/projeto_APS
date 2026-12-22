package br.edu.ifpe.ecommerce.service;
import br.edu.ifpe.ecommerce.dao.*; import br.edu.ifpe.ecommerce.model.*; import br.edu.ifpe.ecommerce.exception.RegraNegocioException; import java.time.*; import java.util.*;
public class PagamentoService{
 private final PagamentoDao pagamentos; private final PedidoDao pedidos;
 public PagamentoService(PagamentoDao p,PedidoDao o){pagamentos=p;pedidos=o;}
 public Pagamento aprovar(Long pedidoId,String forma){Pedido pedido=pedidos.buscarPorId(pedidoId).orElseThrow(()->new RegraNegocioException("Pedido não encontrado."));if(pagamentos.buscarPorPedido(pedidoId).isPresent())throw new RegraNegocioException("Pedido já possui pagamento.");Pagamento p=new Pagamento();p.setPedidoId(pedidoId);p.setValor(pedido.getValorTotal());p.setFormaPagamento(forma);p.setStatus("APROVADO");p.setDataAprovacao(LocalDate.now());pagamentos.inserir(p);pedido.setStatus("PAGO");pedidos.atualizar(pedido);return pagamentos.buscarPorPedido(pedidoId).orElse(p);}
 public List<Pagamento> listar(){return pagamentos.listarTodos();}
}
