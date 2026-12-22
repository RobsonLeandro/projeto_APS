package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.model.Categoria; import java.util.*;
public class CategoriaDao implements DAO<Categoria>{
 private Categoria map(java.sql.ResultSet r)throws java.sql.SQLException{Categoria x=new Categoria();x.setId(r.getLong("id"));x.setNome(r.getString("nome"));return x;}
 public Categoria inserir(Categoria x){x.setId(Jdbc.insert("INSERT INTO categorias(nome) VALUES(?)",p->p.setString(1,x.getNome())));return x;}
 public Optional<Categoria> buscarPorId(Long id){return Optional.ofNullable(Jdbc.one("SELECT * FROM categorias WHERE id=?",p->p.setLong(1,id),this::map));}
 public List<Categoria> listarTodos(){return Jdbc.list("SELECT * FROM categorias ORDER BY nome",p->{},this::map);}
 public boolean atualizar(Categoria x){return Jdbc.update("UPDATE categorias SET nome=? WHERE id=?",p->{p.setString(1,x.getNome());p.setLong(2,x.getId());})>0;}
 public boolean remover(Long id){return Jdbc.update("DELETE FROM categorias WHERE id=?",p->p.setLong(1,id))>0;}
}
