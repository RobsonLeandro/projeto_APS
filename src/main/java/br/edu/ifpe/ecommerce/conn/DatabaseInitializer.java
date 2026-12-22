package br.edu.ifpe.ecommerce.conn;
import java.sql.*; import java.nio.charset.StandardCharsets;
public final class DatabaseInitializer {
 private DatabaseInitializer(){}
 public static void initialize(){
  try(Connection c=ConnectionFactory.getConnection()){
   executarScript(c,"/schema.sql"); executarScript(c,"/data.sql");
  }catch(Exception e){throw new RuntimeException("Falha ao inicializar banco: "+e.getMessage(),e);}
 }
 private static void executarScript(Connection c,String recurso)throws Exception{
  String sql; try(var in=DatabaseInitializer.class.getResourceAsStream(recurso)){
   if(in==null)throw new IllegalStateException("Recurso não encontrado: "+recurso);
   sql=new String(in.readAllBytes(),StandardCharsets.UTF_8);
  }
  for(String comando:sql.split(";")) if(!comando.isBlank()) try(Statement st=c.createStatement()){st.execute(comando);}
 }
}
