package br.edu.ifpe.ecommerce.web;
import java.util.*;
/** Serializador JSON mínimo para Map, List, String, Number, Boolean e null (datas viram texto). */
final class Json{
 private Json(){}
 static String de(Object o){StringBuilder sb=new StringBuilder();escrever(sb,o);return sb.toString();}
 private static void escrever(StringBuilder sb,Object o){
  if(o==null)sb.append("null");
  else if(o instanceof Number||o instanceof Boolean)sb.append(o);
  else if(o instanceof Map<?,?> m){sb.append('{');boolean p=true;for(var e:m.entrySet()){if(!p)sb.append(',');p=false;texto(sb,String.valueOf(e.getKey()));sb.append(':');escrever(sb,e.getValue());}sb.append('}');}
  else if(o instanceof Collection<?> c){sb.append('[');boolean p=true;for(Object x:c){if(!p)sb.append(',');p=false;escrever(sb,x);}sb.append(']');}
  else texto(sb,String.valueOf(o));
 }
 private static void texto(StringBuilder sb,String s){
  sb.append('"');for(char ch:s.toCharArray())switch(ch){case '"'->sb.append("\\\"");case '\\'->sb.append("\\\\");case '\n'->sb.append("\\n");case '\r'->sb.append("\\r");case '\t'->sb.append("\\t");default->{if(ch<0x20)sb.append(String.format("\\u%04x",(int)ch));else sb.append(ch);}}
  sb.append('"');
 }
 static Map<String,Object> mapa(Object... kv){Map<String,Object> m=new LinkedHashMap<>();for(int i=0;i<kv.length;i+=2)m.put((String)kv[i],kv[i+1]);return m;}
}
