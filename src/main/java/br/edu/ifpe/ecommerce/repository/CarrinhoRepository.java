package br.edu.ifpe.ecommerce.repository;
import br.edu.ifpe.ecommerce.dao.*; import br.edu.ifpe.ecommerce.model.*; import java.util.*;
/** Monta Carrinho -> ItemCarrinho com consultas separadas; sem JOIN e sem IN em lote. */
public class CarrinhoRepository {
 private final CarrinhoDao carrinhoDao; private final ItemCarrinhoDao itemDao;
 public CarrinhoRepository(CarrinhoDao c,ItemCarrinhoDao i){carrinhoDao=c;itemDao=i;}
 public Optional<Carrinho> buscarPorClienteComItens(Long cliente){Optional<Carrinho> c=carrinhoDao.buscarPorCliente(cliente);c.ifPresent(x->x.setItens(itemDao.buscarPorCarrinho(x.getId())));return c;}
}
