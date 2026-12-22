package br.edu.ifpe.ecommerce.service;
import br.edu.ifpe.ecommerce.dao.*; import br.edu.ifpe.ecommerce.model.*; import java.math.*; import java.util.*;
public class DashboardService{
 private final PedidoDao pedidos; private final VariacaoDao variacoes;
 public DashboardService(PedidoDao p,VariacaoDao v){pedidos=p;variacoes=v;}
 public Dashboard calcular(){Dashboard d=new Dashboard();List<Pedido> ps=pedidos.listarTodos();BigDecimal faturamento=BigDecimal.ZERO;int novos=0;for(Pedido p:ps){if("PAGO".equals(p.getStatus()))faturamento=faturamento.add(p.getValorTotal());if("NOVO".equals(p.getStatus()))novos++;}d.setFaturamento(faturamento);d.setPedidoNovo(novos);long pagos=ps.stream().filter(p->"PAGO".equals(p.getStatus())).count();d.setTicketMedio(pagos==0?BigDecimal.ZERO:faturamento.divide(BigDecimal.valueOf(pagos),2,RoundingMode.HALF_UP));d.setEstoqueBaixo(variacoes.listarTodos().stream().filter(v->v.getEstoque()<=5).toList());return d;}
}
