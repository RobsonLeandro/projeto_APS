package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.model.Produto; import java.util.*;
public class ProdutoDao implements DAO<Produto>{
 private Produto map(java.sql.ResultSet r)throws java.sql.SQLException{Produto x=new Produto();x.setId(r.getLong("id"));x.setNome(r.getString("nome"));x.setDescricao(r.getString("descricao"));x.setFoto(r.getString("foto"));x.setPreco(r.getBigDecimal("preco"));x.setCategoriaId(r.getLong("categoria_id"));return x;}
 public Produto inserir(Produto x){x.setId(Jdbc.insert("INSERT INTO produtos(nome,descricao,foto,preco,categoria_id) VALUES(?,?,?,?,?)",p->{p.setString(1,x.getNome());p.setString(2,x.getDescricao());p.setString(3,x.getFoto());p.setBigDecimal(4,x.getPreco());p.setLong(5,x.getCategoriaId());}));return x;}
 public Optional<Produto> buscarPorId(Long id){return Optional.ofNullable(Jdbc.one("SELECT * FROM produtos WHERE id=?",p->p.setLong(1,id),this::map));}
 public List<Produto> listarTodos(){return Jdbc.list("SELECT * FROM produtos ORDER BY nome",p->{},this::map);}
 public List<Produto> buscarPorCategoria(Long id){return Jdbc.list("SELECT * FROM produtos WHERE categoria_id=? ORDER BY nome",p->p.setLong(1,id),this::map);}
 public boolean atualizar(Produto x){return Jdbc.update("UPDATE produtos SET nome=?,descricao=?,foto=?,preco=?,categoria_id=? WHERE id=?",p->{p.setString(1,x.getNome());p.setString(2,x.getDescricao());p.setString(3,x.getFoto());p.setBigDecimal(4,x.getPreco());p.setLong(5,x.getCategoriaId());p.setLong(6,x.getId());})>0;}
 public boolean remover(Long id){return Jdbc.update("DELETE FROM produtos WHERE id=?",p->p.setLong(1,id))>0;}
}
