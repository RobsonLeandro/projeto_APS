ecommerce-ads:



markdown

\# OCEANNE E-COMERCE — Projeto acadêmico ADS



\*\*Instituição:\*\* IFPE — Campus Paulista  

\*\*Curso:\*\* Análise e Desenvolvimento de Sistemas  

\*\*Disciplina:\*\* Análise e Projeto de Sistemas  

\*\*Professor:\*\* David Alain do Nascimento  



\*\*Equipe:\*\*

\-Robson Leandro da Silva

\- Lorena Mielle Lima Silva

\- Matheus Maranhão Rocha dos Santos

\- Rafael Vicente dos Santos

\- 



\---



Projeto Java 21 + JDBC + H2, organizado segundo o material de Análise e Projeto de Sistemas:

`Aplicacao / AplicacaoWeb → EcommerceFacade → Services → Repositories → DAOs → ConnectionFactory → H2`.



\## Requisitos

\- JDK 21

\- Maven 3.9+



\## Executar



Na pasta do projeto (`ecommerce-ads`, onde está o `pom.xml`):



```bash

mvn clean test

mvn exec:java

Interface web

bash

mvn exec:java -Pweb

Depois abra http://localhost:8080 (outra porta: PORT=9090 mvn exec:java -Pweb no Linux/macOS ou set PORT=9090 antes do comando no Windows CMD).



A versão de console continua disponível com mvn exec:java.



Importante: se alterar arquivos em src/main/resources (data.sql, index.html, app.js, style.css), pare o servidor (Ctrl + C), rode mvn clean compile e suba novamente com mvn exec:java -Pweb. O plugin exec não recopia recursos automaticamente.



Telas e funcionalidades da interface web

Início / Produtos: vitrine com busca textual, filtro por categoria, variações com estoque e foto ampliada ao clicar na imagem.



Carrinho: adição por variação, remoção de itens, cálculo de total e finalização de pedido.



Meus pedidos: histórico do cliente e pagamento de pedidos com status NOVO.



Painel: restrito a funcionário (admin/admin123), exibe faturamento, pedidos novos, ticket médio e estoque baixo (≤ 5 unidades).



Acesso demonstrativo

Cliente: login ana, senha 123



Cliente: login bruno, senha 123



Funcionário: login admin, senha admin123



As senhas são fictícias para fins didáticos. Não usar este exemplo como sistema de produção sem implementar hash de senha, autenticação segura e controles adicionais.



Catálogo e dados demonstrativos

O banco H2 persistente é criado em ./data/ecommerce.mv.db. Na primeira execução, schema.sql cria as tabelas e data.sql insere os dados demonstrativos de forma idempotente (WHERE NOT EXISTS e UPDATE condicional), permitindo reiniciar a aplicação sem duplicar registros.



Categorias cadastradas:



Eletrônicos



Acessórios



Vestuário Masculino



Vestuário Feminino



Produtos semeados (8):



Fone Bluetooth (Eletrônicos)



Mouse sem fio (Acessórios)



Camisa Polo Clássica (Vestuário Masculino)



Calça Jeans Slim (Vestuário Masculino)



Jaqueta Corta-Vento (Vestuário Masculino)



Vestido Midi Floral (Vestuário Feminino)



Blusa Canelada (Vestuário Feminino)



Calça Wide Leg Alfaiataria (Vestuário Feminino)



As fotos dos produtos são carregadas por URLs remotas do CDN do Unsplash. Caso a imagem não carregue (por exemplo, sem internet), o front-end exibe automaticamente um emoji representativo da categoria, sem interromper o uso. A pasta src/main/resources/static/img/ pode permanecer vazia.



Funcionalidades demonstradas

Cadastro e consulta de clientes, funcionários, categorias, produtos e variações.



Carrinho: adicionar item por variação, alterar quantidade por acúmulo, remover item e calcular total.



Pedido: finalizar carrinho, reservar/reduzir estoque, copiar preço unitário histórico, consultar pedidos e seus itens.



Pagamento: registrar/aprovar pagamento e atualizar pedido para PAGO.



Dashboard: faturamento, pedidos novos, ticket médio e estoque baixo.



Interface web: busca, filtro por categoria, foto ampliada em modal e sessão via cookie HttpOnly.



Decisão obrigatória do slide de consultas

Foi implementada somente a Abordagem B — Consultas separadas:



O DAO de Pedido busca os pedidos sem JOIN.



Para cada pedido, o Repository chama o DAO de ItemPedido para buscar seus itens.



A montagem do agregado ocorre no Repository.



A quantidade de consultas para listar N pedidos é 1 + N. O mesmo padrão é usado no carrinho (1 + quantidade de carrinhos). Não há implementação de JOIN único nem consultas em lote com IN.



Organização

model: classes do diagrama UML.



dto: objetos de transferência (ResumoPedidoDTO).



dao: SQL explícito e JDBC, um DAO por entidade persistida, além da interface genérica DAO<T> e do utilitário Jdbc.



repository: montagem dos objetos relacionados usando consultas separadas.



service: regras de negócio.



facade: ponto único de entrada dos casos de uso (EcommerceFacade).



conn: criação de conexões (ConnectionFactory) e inicialização do banco (DatabaseInitializer).



exception: exceções de negócio (RegraNegocioException) e de acesso a dados (DataAccessException).



web: interface web. AplicacaoWeb (main) → ServidorWeb (HTTP do próprio JDK + API JSON) → EcommerceFacade. Não contém regra de negócio.



resources/static: index.html, style.css e app.js (HTML/CSS/JS puros, sem frameworks). Fotos opcionais em static/img/; atualmente as fotos vêm do Unsplash via URL cadastrada no banco.



Observações sobre o diagrama de classes

As classes Usuario, Cliente e Funcionario foram implementadas com herança. Produto referencia Categoria e possui Variacao; Carrinho contém ItemCarrinho; Pedido contém ItemPedido e possui Pagamento. Status é mantida como cadastro e associada ao pedido. Dashboard calcula indicadores a partir dos repositórios.



As operações de negócio indicadas nas entidades do diagrama (como adicionarItem, finalizarPedido e aprovarPagamento) foram transpostas para a camada service, mantendo as classes de model como POJOs, conforme o padrão Service Layer adotado na disciplina. Valores monetários usam BigDecimal (em vez de float/double), e identificadores usam Long (BIGINT)

"# projeto_APS" 
