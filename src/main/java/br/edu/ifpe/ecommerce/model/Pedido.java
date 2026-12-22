package br.edu.ifpe.ecommerce.model;
public class Pedido {
 private Long id; private Long clienteId; private java.time.LocalDateTime dataCriacao; private String status; private java.math.BigDecimal valorTotal; private java.util.List<ItemPedido> itens = new java.util.ArrayList<>();
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Long getClienteId(){return clienteId;} public void setClienteId(Long clienteId){this.clienteId=clienteId;}
 public java.time.LocalDateTime getDataCriacao(){return dataCriacao;} public void setDataCriacao(java.time.LocalDateTime dataCriacao){this.dataCriacao=dataCriacao;}
 public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
 public java.math.BigDecimal getValorTotal(){return valorTotal;} public void setValorTotal(java.math.BigDecimal valorTotal){this.valorTotal=valorTotal;}
 public java.util.List<ItemPedido> getItens(){return itens;} public void setItens(java.util.List<ItemPedido> itens){this.itens=itens;}
}
