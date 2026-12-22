package br.edu.ifpe.ecommerce.dao;
import java.util.*;
public interface DAO<T> {
 T inserir(T entidade); Optional<T> buscarPorId(Long id); List<T> listarTodos();
 boolean atualizar(T entidade); boolean remover(Long id);
}
