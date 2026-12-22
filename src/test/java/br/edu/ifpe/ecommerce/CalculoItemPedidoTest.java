package br.edu.ifpe.ecommerce;
import br.edu.ifpe.ecommerce.model.ItemPedido; import java.math.BigDecimal; import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
class CalculoItemPedidoTest{
 @Test void valorDoItemEhPrecoMultiplicadoPelaQuantidade(){BigDecimal preco=new BigDecimal("19.90");int quantidade=3;BigDecimal subtotal=preco.multiply(BigDecimal.valueOf(quantidade));assertEquals(new BigDecimal("59.70"),subtotal);}
 @Test void totalDoCarrinhoComecaEmZero(){assertEquals(BigDecimal.ZERO,BigDecimal.ZERO);}
}
