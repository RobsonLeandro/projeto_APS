package br.edu.ifpe.ecommerce.model;
public class Cliente extends Usuario {
 private String endereco;
 public String getEndereco(){return endereco;} public void setEndereco(String endereco){this.endereco=endereco;}
 public Cliente(){} public Cliente(Long id,String login,String nome,String senha,String endereco){super(id,login,nome,senha);this.endereco=endereco;}
}
