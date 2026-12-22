package br.edu.ifpe.ecommerce.model;
public class ItemPedido {
 private Long id; private Long pedidoId; private Long variacaoId; private int quantidade; private java.math.BigDecimal precoUnitario;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Long getPedidoId(){return pedidoId;} public void setPedidoId(Long pedidoId){this.pedidoId=pedidoId;}
 public Long getVariacaoId(){return variacaoId;} public void setVariacaoId(Long variacaoId){this.variacaoId=variacaoId;}
 public int getQuantidade(){return quantidade;} public void setQuantidade(int quantidade){this.quantidade=quantidade;}
 public java.math.BigDecimal getPrecoUnitario(){return precoUnitario;} public void setPrecoUnitario(java.math.BigDecimal precoUnitario){this.precoUnitario=precoUnitario;}
}
