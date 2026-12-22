package br.edu.ifpe.ecommerce.model;
public class Dashboard {
 private java.math.BigDecimal faturamento=java.math.BigDecimal.ZERO; private int pedidoNovo; private java.math.BigDecimal ticketMedio=java.math.BigDecimal.ZERO; private java.util.List<Variacao> estoqueBaixo=new java.util.ArrayList<>();
 public java.math.BigDecimal getFaturamento(){return faturamento;} public void setFaturamento(java.math.BigDecimal faturamento){this.faturamento=faturamento;}
 public int getPedidoNovo(){return pedidoNovo;} public void setPedidoNovo(int pedidoNovo){this.pedidoNovo=pedidoNovo;}
 public java.math.BigDecimal getTicketMedio(){return ticketMedio;} public void setTicketMedio(java.math.BigDecimal ticketMedio){this.ticketMedio=ticketMedio;}
 public java.util.List<Variacao> getEstoqueBaixo(){return estoqueBaixo;} public void setEstoqueBaixo(java.util.List<Variacao> estoqueBaixo){this.estoqueBaixo=estoqueBaixo;}
}
