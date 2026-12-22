package br.edu.ifpe.ecommerce.web;
import br.edu.ifpe.ecommerce.conn.DatabaseInitializer;
/** Ponto de entrada da interface web: AplicacaoWeb → ServidorWeb → EcommerceFacade → ... → H2. */
public class AplicacaoWeb{
 public static void main(String[] args)throws Exception{
  int porta=args.length>0?Integer.parseInt(args[0]):Integer.parseInt(System.getenv().getOrDefault("PORT","8080"));
  DatabaseInitializer.initialize();
  new ServidorWeb(porta).iniciar();
  System.out.println("E-commerce ADS no ar: http://localhost:"+porta+"  (Ctrl+C para encerrar)");
 }
}
