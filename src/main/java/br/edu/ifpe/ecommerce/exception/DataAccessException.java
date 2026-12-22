package br.edu.ifpe.ecommerce.exception;
public class DataAccessException extends RuntimeException {
 public DataAccessException(String mensagem, Throwable causa){super(mensagem,causa);}
}
