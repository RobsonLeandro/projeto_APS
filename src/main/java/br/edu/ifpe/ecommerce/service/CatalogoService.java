package br.edu.ifpe.ecommerce.service;
import br.edu.ifpe.ecommerce.dao.*; import br.edu.ifpe.ecommerce.model.*; import br.edu.ifpe.ecommerce.exception.RegraNegocioException; import java.util.*; import java.math.*;
public class CatalogoService{
 private final ProdutoDao produtos; private final CategoriaDao categorias; private final VariacaoDao variacoes;
 public CatalogoService(ProdutoDao p,CategoriaDao c,VariacaoDao v){produtos=p;categorias=c;variacoes=v;}
 public Categoria cadastrarCategoria(String nome){if(nome==null||nome.isBlank())throw new RegraNegocioException("Nome da categoria obrigatório.");Categoria c=new Categoria();c.setNome(nome);return categorias.inserir(c);}
 public Produto cadastrarProduto(String nome,String descricao,String foto,BigDecimal preco,Long categoriaId){if(nome==null||nome.isBlank()||preco==null||preco.signum()<0)throw new RegraNegocioException("Dados de produto inválidos.");categorias.buscarPorId(categoriaId).orElseThrow(()->new RegraNegocioException("Categoria não encontrada."));Produto p=new Produto();p.setNome(nome);p.setDescricao(descricao);p.setFoto(foto);p.setPreco(preco);p.setCategoriaId(categoriaId);return produtos.inserir(p);}
 public Variacao cadastrarVariacao(Long produtoId,String cor,String tamanho,int estoque){produtos.buscarPorId(produtoId).orElseThrow(()->new RegraNegocioException("Produto não encontrado."));if(estoque<0)throw new RegraNegocioException("Estoque inválido.");Variacao v=new Variacao();v.setProdutoId(produtoId);v.setCor(cor);v.setTamanho(tamanho);v.setEstoque(estoque);return variacoes.inserir(v);}
 public List<Produto> listarProdutos(){return produtos.listarTodos();} public List<Categoria> listarCategorias(){return categorias.listarTodos();}
 public List<Variacao> listarVariacoes(){return variacoes.listarTodos();}
 public Produto buscarProduto(Long id){return produtos.buscarPorId(id).orElseThrow(()->new RegraNegocioException("Produto não encontrado."));}
}
