package br.edu.ifpe.ecommerce.service;
import br.edu.ifpe.ecommerce.dao.*; import br.edu.ifpe.ecommerce.model.*; import br.edu.ifpe.ecommerce.exception.RegraNegocioException; import java.util.*;
/** Autenticação didática (senha em texto puro, conforme o README). Retorna Cliente ou Funcionario. */
public class AutenticacaoService{
 private final ClienteDao clientes; private final FuncionarioDao funcionarios;
 public AutenticacaoService(ClienteDao c,FuncionarioDao f){clientes=c;funcionarios=f;}
 public Usuario autenticar(String login,String senha){
  if(login==null||senha==null)throw new RegraNegocioException("Informe login e senha.");
  Optional<Cliente> c=clientes.buscarPorLogin(login);
  if(c.isPresent()&&senha.equals(c.get().getSenha()))return c.get();
  for(Funcionario f:funcionarios.listarTodos())if(login.equals(f.getLogin())&&senha.equals(f.getSenha()))return f;
  throw new RegraNegocioException("Login ou senha inválidos.");
 }
}
