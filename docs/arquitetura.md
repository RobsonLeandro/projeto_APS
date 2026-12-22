# Arquitetura e rastreabilidade

|Elemento do material|Adaptação no e-commerce|
|-|-|
|Aplicacao|Menu de demonstração e consumidor dos casos de uso|
|AplicacaoWeb / ServidorWeb|Segundo consumidor da Facade: interface web (pacote `web`), sem regras de negócio|
|AutenticacaoService|Valida login/senha de cliente ou funcionário para a interface web|
|LocadoraFacade|EcommerceFacade|
|ClienteService / VeiculoService / LocacaoService|ClienteService, CatalogoService, CarrinhoService, PedidoService, PagamentoService|
|Repository|PedidoRepository e CarrinhoRepository|
|DAO|Um DAO por entidade/tabela persistida|
|ConnectionFactory|Centraliza conexões JDBC com H2|
|DTO|ResumoPedidoDTO representa dados de saída|
|Banco|H2 relacional, schema.sql + data.sql|

## Consultas separadas 

O Repository primeiro busca os pedidos no `PedidoDao`. Depois percorre cada pedido e solicita os itens ao `ItemPedidoDao.buscarPorPedido(id)`. Assim, o SQL de cada DAO acessa sua própria tabela e a montagem do agregado fica no Repository. Para N pedidos, o total é `1 + N` consultas. O código deliberadamente não implementa JOIN nem IN em lote.

## Regras de negócio principais

* Cliente precisa informar nome, login, senha e endereço.
* Login de cliente deve ser único.
* Produto deve possuir categoria e preço não negativo.
* Variação pertence a um produto e não pode iniciar com estoque negativo.
* Quantidade de item deve ser positiva.
* Não é permitido adicionar ao carrinho quantidade maior que o estoque disponível.
* Finalização exige carrinho com itens e estoque suficiente.
* O preço unitário do item do pedido é copiado do produto no momento da finalização, preservando o histórico.
* Pagamento aprovado atualiza o pedido para `PAGO`.
* Faturamento considera somente pedidos com status `PAGO`.

## Observação acadêmica

A implementação é didática. O diagrama original possui atributos `float/double` para valores monetários; no código foi usado `BigDecimal`, alinhado à orientação do material de requisitos, que recomenda evitar `double` para dinheiro.

