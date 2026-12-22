package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.model.Variacao; import java.util.*;
public class VariacaoDao implements DAO<Variacao>{
 private Variacao map(java.sql.ResultSet r)throws java.sql.SQLException{Variacao x=new Variacao();x.setId(r.getLong("id"));x.setCor(r.getString("cor"));x.setTamanho(r.getString("tamanho"));x.setEstoque(r.getInt("estoque"));x.setProdutoId(r.getLong("produto_id"));return x;}
 public Variacao inserir(Variacao x){x.setId(Jdbc.insert("INSERT INTO variacoes(cor,tamanho,estoque,produto_id) VALUES(?,?,?,?)",p->{p.setString(1,x.getCor());p.setString(2,x.getTamanho());p.setInt(3,x.getEstoque());p.setLong(4,x.getProdutoId());}));return x;}
 public Optional<Variacao> buscarPorId(Long id){return Optional.ofNullable(Jdbc.one("SELECT * FROM variacoes WHERE id=?",p->p.setLong(1,id),this::map));}
 public List<Variacao> listarTodos(){return Jdbc.list("SELECT * FROM variacoes ORDER BY id",p->{},this::map);}
 public List<Variacao> buscarPorProduto(Long id){return Jdbc.list("SELECT * FROM variacoes WHERE produto_id=? ORDER BY id",p->p.setLong(1,id),this::map);}
 public boolean atualizar(Variacao x){return Jdbc.update("UPDATE variacoes SET cor=?,tamanho=?,estoque=?,produto_id=? WHERE id=?",p->{p.setString(1,x.getCor());p.setString(2,x.getTamanho());p.setInt(3,x.getEstoque());p.setLong(4,x.getProdutoId());p.setLong(5,x.getId());})>0;}
 public boolean remover(Long id){return Jdbc.update("DELETE FROM variacoes WHERE id=?",p->p.setLong(1,id))>0;}
 public boolean alterarEstoque(Long id,int quantidade){return Jdbc.update("UPDATE variacoes SET estoque=estoque+? WHERE id=?",p->{p.setInt(1,quantidade);p.setLong(2,id);})>0;}
}
