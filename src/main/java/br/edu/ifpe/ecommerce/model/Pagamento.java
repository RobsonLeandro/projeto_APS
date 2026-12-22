package br.edu.ifpe.ecommerce.model;
public class Pagamento {
 private Long id; private Long pedidoId; private java.time.LocalDate dataAprovacao; private java.math.BigDecimal valor; private String status; private String formaPagamento;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Long getPedidoId(){return pedidoId;} public void setPedidoId(Long pedidoId){this.pedidoId=pedidoId;}
 public java.time.LocalDate getDataAprovacao(){return dataAprovacao;} public void setDataAprovacao(java.time.LocalDate dataAprovacao){this.dataAprovacao=dataAprovacao;}
 public java.math.BigDecimal getValor(){return valor;} public void setValor(java.math.BigDecimal valor){this.valor=valor;}
 public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
 public String getFormaPagamento(){return formaPagamento;} public void setFormaPagamento(String formaPagamento){this.formaPagamento=formaPagamento;}
}
