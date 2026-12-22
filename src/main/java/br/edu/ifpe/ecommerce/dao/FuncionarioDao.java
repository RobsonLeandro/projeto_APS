package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.model.Funcionario; import java.util.*;
/** Persiste Funcionario em consultas independentes, sem JOIN. */
public class FuncionarioDao implements DAO<Funcionario>{
 private Funcionario montar(Long id){return Jdbc.one("SELECT id,login,nome,senha FROM usuarios WHERE id=? AND tipo='FUNCIONARIO'",p->p.setLong(1,id),r->{Funcionario f=new Funcionario();f.setId(r.getLong("id"));f.setLogin(r.getString("login"));f.setNome(r.getString("nome"));f.setSenha(r.getString("senha"));return f;});}
 public Funcionario inserir(Funcionario x){Long id=Jdbc.insert("INSERT INTO usuarios(login,nome,senha,tipo) VALUES(?,?,?,'FUNCIONARIO')",p->{p.setString(1,x.getLogin());p.setString(2,x.getNome());p.setString(3,x.getSenha());});x.setId(id);Jdbc.update("INSERT INTO funcionarios(usuario_id) VALUES(?)",p->p.setLong(1,id));return x;}
 public Optional<Funcionario> buscarPorId(Long id){return Optional.ofNullable(montar(id));}
 public List<Funcionario> listarTodos(){List<Long> ids=Jdbc.list("SELECT usuario_id FROM funcionarios ORDER BY usuario_id",p->{},r->r.getLong("usuario_id"));List<Funcionario> out=new ArrayList<>();for(Long id:ids){Funcionario f=montar(id);if(f!=null)out.add(f);}return out;}
 public boolean atualizar(Funcionario x){return Jdbc.update("UPDATE usuarios SET login=?,nome=?,senha=? WHERE id=? AND tipo='FUNCIONARIO'",p->{p.setString(1,x.getLogin());p.setString(2,x.getNome());p.setString(3,x.getSenha());p.setLong(4,x.getId());})>0;}
 public boolean remover(Long id){Jdbc.update("DELETE FROM funcionarios WHERE usuario_id=?",p->p.setLong(1,id));return Jdbc.update("DELETE FROM usuarios WHERE id=? AND tipo='FUNCIONARIO'",p->p.setLong(1,id))>0;}
}
