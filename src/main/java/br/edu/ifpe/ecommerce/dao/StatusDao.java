package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.model.Status; import java.util.*;
public class StatusDao implements DAO<Status>{
 private Status map(java.sql.ResultSet r)throws java.sql.SQLException{Status x=new Status();x.setId(r.getLong("id"));x.setNome(r.getString("nome"));return x;}
 public Status inserir(Status x){x.setId(Jdbc.insert("INSERT INTO status(nome) VALUES(?)",p->p.setString(1,x.getNome())));return x;}
 public Optional<Status> buscarPorId(Long id){return Optional.ofNullable(Jdbc.one("SELECT * FROM status WHERE id=?",p->p.setLong(1,id),this::map));}
 public List<Status> listarTodos(){return Jdbc.list("SELECT * FROM status ORDER BY id",p->{},this::map);}
 public boolean atualizar(Status x){return Jdbc.update("UPDATE status SET nome=? WHERE id=?",p->{p.setString(1,x.getNome());p.setLong(2,x.getId());})>0;}
 public boolean remover(Long id){return Jdbc.update("DELETE FROM status WHERE id=?",p->p.setLong(1,id))>0;}
}
