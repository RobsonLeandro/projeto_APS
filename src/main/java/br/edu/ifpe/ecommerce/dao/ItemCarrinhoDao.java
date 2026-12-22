package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.model.ItemCarrinho; import java.util.*;
public class ItemCarrinhoDao implements DAO<ItemCarrinho>{
 private ItemCarrinho map(java.sql.ResultSet r)throws java.sql.SQLException{ItemCarrinho x=new ItemCarrinho();x.setId(r.getLong("id"));x.setCarrinhoId(r.getLong("carrinho_id"));x.setVariacaoId(r.getLong("variacao_id"));x.setQuantidade(r.getInt("quantidade"));return x;}
 public ItemCarrinho inserir(ItemCarrinho x){x.setId(Jdbc.insert("INSERT INTO itens_carrinho(carrinho_id,variacao_id,quantidade) VALUES(?,?,?)",p->{p.setLong(1,x.getCarrinhoId());p.setLong(2,x.getVariacaoId());p.setInt(3,x.getQuantidade());}));return x;}
 public Optional<ItemCarrinho> buscarPorId(Long id){return Optional.ofNullable(Jdbc.one("SELECT * FROM itens_carrinho WHERE id=?",p->p.setLong(1,id),this::map));}
 public List<ItemCarrinho> listarTodos(){return Jdbc.list("SELECT * FROM itens_carrinho ORDER BY id",p->{},this::map);}
 public List<ItemCarrinho> buscarPorCarrinho(Long id){return Jdbc.list("SELECT * FROM itens_carrinho WHERE carrinho_id=? ORDER BY id",p->p.setLong(1,id),this::map);}
 public boolean atualizar(ItemCarrinho x){return Jdbc.update("UPDATE itens_carrinho SET quantidade=? WHERE id=?",p->{p.setInt(1,x.getQuantidade());p.setLong(2,x.getId());})>0;}
 public boolean remover(Long id){return Jdbc.update("DELETE FROM itens_carrinho WHERE id=?",p->p.setLong(1,id))>0;}
 public boolean removerDoCarrinho(Long carrinho,Long variacao){return Jdbc.update("DELETE FROM itens_carrinho WHERE carrinho_id=? AND variacao_id=?",p->{p.setLong(1,carrinho);p.setLong(2,variacao);})>0;}
}
