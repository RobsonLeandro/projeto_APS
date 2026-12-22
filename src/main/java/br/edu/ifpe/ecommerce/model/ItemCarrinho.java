package br.edu.ifpe.ecommerce.model;
public class ItemCarrinho {
 private Long id; private Long carrinhoId; private Long variacaoId; private int quantidade;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Long getCarrinhoId(){return carrinhoId;} public void setCarrinhoId(Long carrinhoId){this.carrinhoId=carrinhoId;}
 public Long getVariacaoId(){return variacaoId;} public void setVariacaoId(Long variacaoId){this.variacaoId=variacaoId;}
 public int getQuantidade(){return quantidade;} public void setQuantidade(int quantidade){this.quantidade=quantidade;}
}
