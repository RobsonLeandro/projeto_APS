package br.edu.ifpe.ecommerce.model;
public class Carrinho {
 private Long id; private Long clienteId; private java.util.List<ItemCarrinho> itens = new java.util.ArrayList<>();
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Long getClienteId(){return clienteId;} public void setClienteId(Long clienteId){this.clienteId=clienteId;}
 public java.util.List<ItemCarrinho> getItens(){return itens;} public void setItens(java.util.List<ItemCarrinho> itens){this.itens=itens;}
}
