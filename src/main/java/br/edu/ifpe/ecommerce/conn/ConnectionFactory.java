package br.edu.ifpe.ecommerce.conn;
import java.sql.*;
public final class ConnectionFactory {
 private static final String URL="jdbc:h2:file:./data/ecommerce;DB_CLOSE_ON_EXIT=FALSE";
 private ConnectionFactory(){}
 public static Connection getConnection() throws SQLException {
  java.nio.file.Path p=java.nio.file.Path.of("data"); try{java.nio.file.Files.createDirectories(p);}catch(java.io.IOException e){throw new SQLException(e);}
  return DriverManager.getConnection(URL,"sa","");
 }
}
