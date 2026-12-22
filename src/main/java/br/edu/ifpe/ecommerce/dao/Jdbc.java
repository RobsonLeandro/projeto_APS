package br.edu.ifpe.ecommerce.dao;
import br.edu.ifpe.ecommerce.conn.ConnectionFactory; import br.edu.ifpe.ecommerce.exception.DataAccessException;
import java.sql.*; import java.util.*;
public final class Jdbc {
 private Jdbc(){}
 public static <T> T one(String sql, Binder binder, Mapper<T> mapper){
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement(sql)){binder.bind(p);try(ResultSet r=p.executeQuery()){return r.next()?mapper.map(r):null;}}
  catch(SQLException e){throw new DataAccessException("Erro ao consultar banco",e);}
 }
 public static <T> List<T> list(String sql,Binder binder,Mapper<T> mapper){
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement(sql)){binder.bind(p);try(ResultSet r=p.executeQuery()){List<T> out=new ArrayList<>();while(r.next())out.add(mapper.map(r));return out;}}
  catch(SQLException e){throw new DataAccessException("Erro ao listar dados",e);}
 }
 public static int update(String sql,Binder binder){
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){binder.bind(p);int n=p.executeUpdate();return n;}
  catch(SQLException e){throw new DataAccessException("Erro ao alterar banco",e);}
 }
 public static Long insert(String sql,Binder binder){
  try(Connection c=ConnectionFactory.getConnection();PreparedStatement p=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){binder.bind(p);p.executeUpdate();try(ResultSet k=p.getGeneratedKeys()){return k.next()?k.getLong(1):null;}}
  catch(SQLException e){throw new DataAccessException("Erro ao inserir no banco",e);}
 }
 @FunctionalInterface public interface Binder{void bind(PreparedStatement p)throws SQLException;}
 @FunctionalInterface public interface Mapper<T>{T map(ResultSet r)throws SQLException;}
}
