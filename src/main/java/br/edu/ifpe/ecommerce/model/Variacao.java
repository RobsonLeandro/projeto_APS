package br.edu.ifpe.ecommerce.model;
public class Variacao {
 private Long id; private String cor; private String tamanho; private int estoque; private Long produtoId;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getCor(){return cor;} public void setCor(String cor){this.cor=cor;}
 public String getTamanho(){return tamanho;} public void setTamanho(String tamanho){this.tamanho=tamanho;}
 public int getEstoque(){return estoque;} public void setEstoque(int estoque){this.estoque=estoque;}
 public Long getProdutoId(){return produtoId;} public void setProdutoId(Long produtoId){this.produtoId=produtoId;}
}
