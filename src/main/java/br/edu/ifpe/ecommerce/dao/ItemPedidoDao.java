package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.model.ItemPedido; import java.util.*;
public class ItemPedidoDao implements DAO<ItemPedido>{
 private ItemPedido map(java.sql.ResultSet r)throws java.sql.SQLException{ItemPedido x=new ItemPedido();x.setId(r.getLong("id"));x.setPedidoId(r.getLong("pedido_id"));x.setVariacaoId(r.getLong("variacao_id"));x.setQuantidade(r.getInt("quantidade"));x.setPrecoUnitario(r.getBigDecimal("preco_unitario"));return x;}
 public ItemPedido inserir(ItemPedido x){x.setId(Jdbc.insert("INSERT INTO itens_pedido(pedido_id,variacao_id,quantidade,preco_unitario) VALUES(?,?,?,?)",p->{p.setLong(1,x.getPedidoId());p.setLong(2,x.getVariacaoId());p.setInt(3,x.getQuantidade());p.setBigDecimal(4,x.getPrecoUnitario());}));return x;}
 public Optional<ItemPedido> buscarPorId(Long id){return Optional.ofNullable(Jdbc.one("SELECT * FROM itens_pedido WHERE id=?",p->p.setLong(1,id),this::map));}
 public List<ItemPedido> listarTodos(){return Jdbc.list("SELECT * FROM itens_pedido ORDER BY id",p->{},this::map);}
 public List<ItemPedido> buscarPorPedido(Long id){return Jdbc.list("SELECT * FROM itens_pedido WHERE pedido_id=? ORDER BY id",p->p.setLong(1,id),this::map);}
 public boolean atualizar(ItemPedido x){return Jdbc.update("UPDATE itens_pedido SET pedido_id=?,variacao_id=?,quantidade=?,preco_unitario=? WHERE id=?",p->{p.setLong(1,x.getPedidoId());p.setLong(2,x.getVariacaoId());p.setInt(3,x.getQuantidade());p.setBigDecimal(4,x.getPrecoUnitario());p.setLong(5,x.getId());})>0;}
 public boolean remover(Long id){return Jdbc.update("DELETE FROM itens_pedido WHERE id=?",p->p.setLong(1,id))>0;}
}
