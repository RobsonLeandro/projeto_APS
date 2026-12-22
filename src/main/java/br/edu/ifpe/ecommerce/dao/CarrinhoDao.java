package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.model.Carrinho; import java.util.*;
public class CarrinhoDao implements DAO<Carrinho>{
 private Carrinho map(java.sql.ResultSet r)throws java.sql.SQLException{Carrinho x=new Carrinho();x.setId(r.getLong("id"));x.setClienteId(r.getLong("cliente_id"));return x;}
 public Carrinho inserir(Carrinho x){x.setId(Jdbc.insert("INSERT INTO carrinhos(cliente_id) VALUES(?)",p->p.setLong(1,x.getClienteId())));return x;}
 public Optional<Carrinho> buscarPorId(Long id){return Optional.ofNullable(Jdbc.one("SELECT * FROM carrinhos WHERE id=?",p->p.setLong(1,id),this::map));}
 public Optional<Carrinho> buscarPorCliente(Long id){return Optional.ofNullable(Jdbc.one("SELECT * FROM carrinhos WHERE cliente_id=? ORDER BY id DESC FETCH FIRST 1 ROW ONLY",p->p.setLong(1,id),this::map));}
 public List<Carrinho> listarTodos(){return Jdbc.list("SELECT * FROM carrinhos ORDER BY id",p->{},this::map);}
 public boolean atualizar(Carrinho x){return false;}
 public boolean remover(Long id){return Jdbc.update("DELETE FROM carrinhos WHERE id=?",p->p.setLong(1,id))>0;}
}
