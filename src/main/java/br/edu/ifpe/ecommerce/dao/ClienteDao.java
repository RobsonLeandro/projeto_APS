package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.model.Cliente; import java.util.*;
/** Persiste Cliente nas tabelas usuarios e clientes sem JOIN: consultas independentes. */
public class ClienteDao implements DAO<Cliente>{
 private Cliente montar(Long id){
  var u=Jdbc.one("SELECT id,login,nome,senha FROM usuarios WHERE id=? AND tipo='CLIENTE'",p->p.setLong(1,id),
   r->{Cliente c=new Cliente();c.setId(r.getLong("id"));c.setLogin(r.getString("login"));c.setNome(r.getString("nome"));c.setSenha(r.getString("senha"));return c;});
  if(u==null)return null;
  String endereco=Jdbc.one("SELECT endereco FROM clientes WHERE usuario_id=?",p->p.setLong(1,id),r->r.getString("endereco"));
  u.setEndereco(endereco);return u;
 }
 public Cliente inserir(Cliente x){Long id=Jdbc.insert("INSERT INTO usuarios(login,nome,senha,tipo) VALUES(?,?,?,'CLIENTE')",p->{p.setString(1,x.getLogin());p.setString(2,x.getNome());p.setString(3,x.getSenha());});x.setId(id);Jdbc.update("INSERT INTO clientes(usuario_id,endereco) VALUES(?,?)",p->{p.setLong(1,id);p.setString(2,x.getEndereco());});return x;}
 public Optional<Cliente> buscarPorId(Long id){return Optional.ofNullable(montar(id));}
 public Optional<Cliente> buscarPorLogin(String login){Long id=Jdbc.one("SELECT id FROM usuarios WHERE login=? AND tipo='CLIENTE'",p->p.setString(1,login),r->r.getLong("id"));return id==null?Optional.empty():buscarPorId(id);}
 public List<Cliente> listarTodos(){List<Long> ids=Jdbc.list("SELECT id FROM usuarios WHERE tipo='CLIENTE' ORDER BY nome",p->{},r->r.getLong("id"));List<Cliente> out=new ArrayList<>();for(Long id:ids){Cliente c=montar(id);if(c!=null)out.add(c);}return out;}
 public boolean atualizar(Cliente x){Jdbc.update("UPDATE usuarios SET login=?,nome=?,senha=? WHERE id=? AND tipo='CLIENTE'",p->{p.setString(1,x.getLogin());p.setString(2,x.getNome());p.setString(3,x.getSenha());p.setLong(4,x.getId());});return Jdbc.update("UPDATE clientes SET endereco=? WHERE usuario_id=?",p->{p.setString(1,x.getEndereco());p.setLong(2,x.getId());})>0;}
 public boolean remover(Long id){Jdbc.update("DELETE FROM clientes WHERE usuario_id=?",p->p.setLong(1,id));return Jdbc.update("DELETE FROM usuarios WHERE id=? AND tipo='CLIENTE'",p->p.setLong(1,id))>0;}
}
