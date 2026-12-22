package br.edu.ifpe.ecommerce.service;
import br.edu.ifpe.ecommerce.dao.ClienteDao; import br.edu.ifpe.ecommerce.model.Cliente; import br.edu.ifpe.ecommerce.exception.RegraNegocioException; import java.util.*;
public class ClienteService{
 private final ClienteDao dao; public ClienteService(ClienteDao d){dao=d;}
 public Cliente cadastrar(Cliente c){validar(c);if(dao.buscarPorLogin(c.getLogin()).isPresent())throw new RegraNegocioException("Login já cadastrado.");return dao.inserir(c);}
 public List<Cliente> listar(){return dao.listarTodos();}
 public Cliente buscar(Long id){return dao.buscarPorId(id).orElseThrow(()->new RegraNegocioException("Cliente não encontrado."));}
 public boolean atualizar(Cliente c){validar(c);return dao.atualizar(c);}
 public boolean remover(Long id){return dao.remover(id);}
 private void validar(Cliente c){if(c.getNome()==null||c.getNome().isBlank()||c.getLogin()==null||c.getLogin().isBlank()||c.getSenha()==null||c.getSenha().isBlank()||c.getEndereco()==null||c.getEndereco().isBlank())throw new RegraNegocioException("Preencha nome, login, senha e endereço.");}
}
