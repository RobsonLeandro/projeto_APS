package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.model.Pagamento; import java.util.*;
public class PagamentoDao implements DAO<Pagamento>{
 private Pagamento map(java.sql.ResultSet r)throws java.sql.SQLException{Pagamento x=new Pagamento();x.setId(r.getLong("id"));x.setPedidoId(r.getLong("pedido_id"));java.sql.Date d=r.getDate("data_aprovacao");x.setDataAprovacao(d==null?null:d.toLocalDate());x.setValor(r.getBigDecimal("valor"));x.setStatus(r.getString("status"));x.setFormaPagamento(r.getString("forma_pagamento"));return x;}
 public Pagamento inserir(Pagamento x){x.setId(Jdbc.insert("INSERT INTO pagamentos(pedido_id,data_aprovacao,valor,status,forma_pagamento) VALUES(?,?,?,?,?)",p->{p.setLong(1,x.getPedidoId());p.setDate(2,x.getDataAprovacao()==null?null:java.sql.Date.valueOf(x.getDataAprovacao()));p.setBigDecimal(3,x.getValor());p.setString(4,x.getStatus());p.setString(5,x.getFormaPagamento());}));return x;}
 public Optional<Pagamento> buscarPorId(Long id){return Optional.ofNullable(Jdbc.one("SELECT * FROM pagamentos WHERE id=?",p->p.setLong(1,id),this::map));}
 public Optional<Pagamento> buscarPorPedido(Long id){return Optional.ofNullable(Jdbc.one("SELECT * FROM pagamentos WHERE pedido_id=?",p->p.setLong(1,id),this::map));}
 public List<Pagamento> listarTodos(){return Jdbc.list("SELECT * FROM pagamentos ORDER BY id",p->{},this::map);}
 public boolean atualizar(Pagamento x){return Jdbc.update("UPDATE pagamentos SET data_aprovacao=?,valor=?,status=?,forma_pagamento=? WHERE id=?",p->{p.setDate(1,x.getDataAprovacao()==null?null:java.sql.Date.valueOf(x.getDataAprovacao()));p.setBigDecimal(2,x.getValor());p.setString(3,x.getStatus());p.setString(4,x.getFormaPagamento());p.setLong(5,x.getId());})>0;}
 public boolean remover(Long id){return Jdbc.update("DELETE FROM pagamentos WHERE id=?",p->p.setLong(1,id))>0;}
}
