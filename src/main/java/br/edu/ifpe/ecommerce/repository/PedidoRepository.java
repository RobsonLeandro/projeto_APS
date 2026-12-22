package br.edu.ifpe.ecommerce.repository;
import br.edu.ifpe.ecommerce.dao.*; import br.edu.ifpe.ecommerce.model.*; import java.util.*;
/** Monta Pedido -> ItemPedido usando exclusivamente consultas separadas (Abordagem B). */
public class PedidoRepository {
 private final PedidoDao pedidoDao; private final ItemPedidoDao itemDao;
 public PedidoRepository(PedidoDao p,ItemPedidoDao i){pedidoDao=p;itemDao=i;}
 public List<Pedido> listarComItens(){List<Pedido> pedidos=pedidoDao.listarTodos();for(Pedido p:pedidos)p.setItens(itemDao.buscarPorPedido(p.getId()));return pedidos;}
 public Optional<Pedido> buscarComItens(Long id){Optional<Pedido> op=pedidoDao.buscarPorId(id);op.ifPresent(p->p.setItens(itemDao.buscarPorPedido(p.getId())));return op;}
 public List<Pedido> buscarPorClienteComItens(Long clienteId){List<Pedido> pedidos=pedidoDao.buscarPorCliente(clienteId);for(Pedido p:pedidos)p.setItens(itemDao.buscarPorPedido(p.getId()));return pedidos;}
}
