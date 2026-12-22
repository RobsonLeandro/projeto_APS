package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.model.Pedido; import java.util.*;
/** DAO de Pedido consulta somente a tabela pedidos; sem JOIN. */
public class PedidoDao implements DAO<Pedido>{
 private Pedido map(java.sql.ResultSet r)throws java.sql.SQLException{Pedido x=new Pedido();x.setId(r.getLong("id"));x.setClienteId(r.getLong("cliente_id"));x.setDataCriacao(r.getTimestamp("data_criacao").toLocalDateTime());x.setStatus(r.getString("status_nome"));x.setValorTotal(r.getBigDecimal("valor_total"));return x;}
 public Pedido inserir(Pedido x){x.setId(Jdbc.insert("INSERT INTO pedidos(cliente_id,status_id,status_nome,valor_total) VALUES(?,(SELECT id FROM status WHERE nome=?),?,?)",p->{p.setLong(1,x.getClienteId());p.setString(2,x.getStatus());p.setString(3,x.getStatus());p.setBigDecimal(4,x.getValorTotal());}));return buscarPorId(x.getId()).orElse(x);}
 public Optional<Pedido> buscarPorId(Long id){return Optional.ofNullable(Jdbc.one("SELECT * FROM pedidos WHERE id=?",p->p.setLong(1,id),this::map));}
 public List<Pedido> listarTodos(){return Jdbc.list("SELECT * FROM pedidos ORDER BY id DESC",p->{},this::map);}
 public List<Pedido> buscarPorCliente(Long id){return Jdbc.list("SELECT * FROM pedidos WHERE cliente_id=? ORDER BY id DESC",p->p.setLong(1,id),this::map);}
 public boolean atualizar(Pedido x){return Jdbc.update("UPDATE pedidos SET status_id=(SELECT id FROM status WHERE nome=?),status_nome=?,valor_total=? WHERE id=?",p->{p.setString(1,x.getStatus());p.setString(2,x.getStatus());p.setBigDecimal(3,x.getValorTotal());p.setLong(4,x.getId());})>0;}
 public boolean remover(Long id){return Jdbc.update("DELETE FROM pedidos WHERE id=?",p->p.setLong(1,id))>0;}
}
