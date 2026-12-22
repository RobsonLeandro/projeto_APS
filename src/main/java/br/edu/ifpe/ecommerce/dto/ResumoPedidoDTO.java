package br.edu.ifpe.ecommerce.dto;
import java.math.BigDecimal; import java.time.LocalDateTime;
public record ResumoPedidoDTO(Long id,String cliente,String status,LocalDateTime dataCriacao,BigDecimal valorTotal,int quantidadeItens) {}
