INSERT INTO usuarios(login,nome,senha,tipo) SELECT 'ana','Ana Souza','123','CLIENTE' WHERE NOT EXISTS(SELECT 1 FROM usuarios WHERE login='ana');
INSERT INTO usuarios(login,nome,senha,tipo) SELECT 'bruno','Bruno Lima','123','CLIENTE' WHERE NOT EXISTS(SELECT 1 FROM usuarios WHERE login='bruno');
INSERT INTO usuarios(login,nome,senha,tipo) SELECT 'admin','Administrador','admin123','FUNCIONARIO' WHERE NOT EXISTS(SELECT 1 FROM usuarios WHERE login='admin');
INSERT INTO clientes(usuario_id,endereco) SELECT id,'Rua das Flores, 100 - Recife/PE' FROM usuarios WHERE login='ana' AND NOT EXISTS(SELECT 1 FROM clientes WHERE usuario_id=usuarios.id);
INSERT INTO clientes(usuario_id,endereco) SELECT id,'Av. Central, 250 - Paulista/PE' FROM usuarios WHERE login='bruno' AND NOT EXISTS(SELECT 1 FROM clientes WHERE usuario_id=usuarios.id);
INSERT INTO funcionarios(usuario_id) SELECT id FROM usuarios WHERE login='admin' AND NOT EXISTS(SELECT 1 FROM funcionarios WHERE usuario_id=usuarios.id);

INSERT INTO categorias(nome) SELECT 'Eletrônicos' WHERE NOT EXISTS(SELECT 1 FROM categorias WHERE nome='Eletrônicos');
INSERT INTO categorias(nome) SELECT 'Acessórios' WHERE NOT EXISTS(SELECT 1 FROM categorias WHERE nome='Acessórios');
INSERT INTO categorias(nome) SELECT 'Vestuário Masculino' WHERE NOT EXISTS(SELECT 1 FROM categorias WHERE nome='Vestuário Masculino');
INSERT INTO categorias(nome) SELECT 'Vestuário Feminino' WHERE NOT EXISTS(SELECT 1 FROM categorias WHERE nome='Vestuário Feminino');

INSERT INTO produtos(nome,descricao,foto,preco,categoria_id)
 SELECT 'Fone Bluetooth','Fone sem fio com estojo de carregamento','https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=600&q=80',129.90,id FROM categorias WHERE nome='Eletrônicos'
 AND NOT EXISTS(SELECT 1 FROM produtos WHERE nome='Fone Bluetooth');
INSERT INTO produtos(nome,descricao,foto,preco,categoria_id)
 SELECT 'Mouse sem fio','Mouse óptico USB','https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?auto=format&fit=crop&w=600&q=80',59.90,id FROM categorias WHERE nome='Acessórios'
 AND NOT EXISTS(SELECT 1 FROM produtos WHERE nome='Mouse sem fio');

INSERT INTO produtos(nome,descricao,foto,preco,categoria_id)
 SELECT 'Camisa Polo Clássica','Camisa polo em algodão piquê com toque macio','https://images.unsplash.com/photo-1586363104862-3a5e2ab60d99?auto=format&fit=crop&w=600&q=80',89.90,id FROM categorias WHERE nome='Vestuário Masculino'
 AND NOT EXISTS(SELECT 1 FROM produtos WHERE nome='Camisa Polo Clássica');
INSERT INTO produtos(nome,descricao,foto,preco,categoria_id)
 SELECT 'Calça Jeans Slim','Calça jeans masculina com lavagem escura e elastano','https://images.unsplash.com/photo-1542272604-787c3835535d?auto=format&fit=crop&w=600&q=80',159.90,id FROM categorias WHERE nome='Vestuário Masculino'
 AND NOT EXISTS(SELECT 1 FROM produtos WHERE nome='Calça Jeans Slim');
INSERT INTO produtos(nome,descricao,foto,preco,categoria_id)
 SELECT 'Jaqueta Corta-Vento','Jaqueta leve resistente à água com capuz','https://images.unsplash.com/photo-1551028719-00167b16eac5?auto=format&fit=crop&w=600&q=80',219.90,id FROM categorias WHERE nome='Vestuário Masculino'
 AND NOT EXISTS(SELECT 1 FROM produtos WHERE nome='Jaqueta Corta-Vento');

INSERT INTO produtos(nome,descricao,foto,preco,categoria_id)
 SELECT 'Vestido Midi Floral','Vestido midi leve com estampa floral e alças finas','https://images.unsplash.com/photo-1595777457583-95e059d581b8?auto=format&fit=crop&w=600&q=80',169.90,id FROM categorias WHERE nome='Vestuário Feminino'
 AND NOT EXISTS(SELECT 1 FROM produtos WHERE nome='Vestido Midi Floral');
INSERT INTO produtos(nome,descricao,foto,preco,categoria_id)
 SELECT 'Blusa Canelada','Blusa básica canelada de manga curta','https://images.unsplash.com/photo-1564257631407-4deb1f99d992?auto=format&fit=crop&w=600&q=80',69.90,id FROM categorias WHERE nome='Vestuário Feminino'
 AND NOT EXISTS(SELECT 1 FROM produtos WHERE nome='Blusa Canelada');
INSERT INTO produtos(nome,descricao,foto,preco,categoria_id)
 SELECT 'Calça Wide Leg Alfaiataria','Calça pantalona de alfaiataria com caimento fluido','https://images.unsplash.com/photo-1594633312681-425c7b97ccd1?auto=format&fit=crop&w=600&q=80',149.90,id FROM categorias WHERE nome='Vestuário Feminino'
 AND NOT EXISTS(SELECT 1 FROM produtos WHERE nome='Calça Wide Leg Alfaiataria');

INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Preto','Único',25,id FROM produtos WHERE nome='Fone Bluetooth'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Preto' AND tamanho='Único');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Branco','Único',18,id FROM produtos WHERE nome='Fone Bluetooth'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Branco' AND tamanho='Único');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Preto','Único',40,id FROM produtos WHERE nome='Mouse sem fio'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Preto' AND tamanho='Único');

INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Azul','P',12,id FROM produtos WHERE nome='Camisa Polo Clássica'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Azul' AND tamanho='P');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Azul','M',15,id FROM produtos WHERE nome='Camisa Polo Clássica'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Azul' AND tamanho='M');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Azul','G',10,id FROM produtos WHERE nome='Camisa Polo Clássica'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Azul' AND tamanho='G');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Preto','M',8,id FROM produtos WHERE nome='Camisa Polo Clássica'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Preto' AND tamanho='M');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Branco','G',5,id FROM produtos WHERE nome='Camisa Polo Clássica'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Branco' AND tamanho='G');

INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Azul Escuro','38',10,id FROM produtos WHERE nome='Calça Jeans Slim'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Azul Escuro' AND tamanho='38');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Azul Escuro','40',14,id FROM produtos WHERE nome='Calça Jeans Slim'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Azul Escuro' AND tamanho='40');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Azul Escuro','42',9,id FROM produtos WHERE nome='Calça Jeans Slim'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Azul Escuro' AND tamanho='42');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Azul Escuro','44',6,id FROM produtos WHERE nome='Calça Jeans Slim'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Azul Escuro' AND tamanho='44');

INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Preto','M',7,id FROM produtos WHERE nome='Jaqueta Corta-Vento'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Preto' AND tamanho='M');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Preto','G',9,id FROM produtos WHERE nome='Jaqueta Corta-Vento'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Preto' AND tamanho='G');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Verde Militar','G',4,id FROM produtos WHERE nome='Jaqueta Corta-Vento'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Verde Militar' AND tamanho='G');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Verde Militar','GG',8,id FROM produtos WHERE nome='Jaqueta Corta-Vento'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Verde Militar' AND tamanho='GG');

INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Floral','P',10,id FROM produtos WHERE nome='Vestido Midi Floral'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Floral' AND tamanho='P');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Floral','M',12,id FROM produtos WHERE nome='Vestido Midi Floral'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Floral' AND tamanho='M');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Floral','G',8,id FROM produtos WHERE nome='Vestido Midi Floral'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Floral' AND tamanho='G');

INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Branco','P',18,id FROM produtos WHERE nome='Blusa Canelada'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Branco' AND tamanho='P');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Branco','M',20,id FROM produtos WHERE nome='Blusa Canelada'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Branco' AND tamanho='M');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Rosa','M',15,id FROM produtos WHERE nome='Blusa Canelada'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Rosa' AND tamanho='M');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Preto','G',14,id FROM produtos WHERE nome='Blusa Canelada'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Preto' AND tamanho='G');

INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Bege','38',9,id FROM produtos WHERE nome='Calça Wide Leg Alfaiataria'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Bege' AND tamanho='38');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Bege','40',11,id FROM produtos WHERE nome='Calça Wide Leg Alfaiataria'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Bege' AND tamanho='40');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Preto','38',6,id FROM produtos WHERE nome='Calça Wide Leg Alfaiataria'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Preto' AND tamanho='38');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Preto','40',7,id FROM produtos WHERE nome='Calça Wide Leg Alfaiataria'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Preto' AND tamanho='40');
INSERT INTO variacoes(cor,tamanho,estoque,produto_id)
 SELECT 'Preto','42',3,id FROM produtos WHERE nome='Calça Wide Leg Alfaiataria'
 AND NOT EXISTS(SELECT 1 FROM variacoes WHERE produto_id=produtos.id AND cor='Preto' AND tamanho='42');

INSERT INTO status(nome) SELECT 'NOVO' WHERE NOT EXISTS(SELECT 1 FROM status WHERE nome='NOVO');
INSERT INTO status(nome) SELECT 'PAGO' WHERE NOT EXISTS(SELECT 1 FROM status WHERE nome='PAGO');
INSERT INTO status(nome) SELECT 'CANCELADO' WHERE NOT EXISTS(SELECT 1 FROM status WHERE nome='CANCELADO');

-- Atualiza bancos já existentes com as URLs remotas das fotos
UPDATE produtos SET foto='https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=600&q=80' WHERE nome='Fone Bluetooth' AND (foto IS NULL OR foto NOT LIKE 'http%');
UPDATE produtos SET foto='https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?auto=format&fit=crop&w=600&q=80' WHERE nome='Mouse sem fio' AND (foto IS NULL OR foto NOT LIKE 'http%');
UPDATE produtos SET foto='https://images.unsplash.com/photo-1586363104862-3a5e2ab60d99?auto=format&fit=crop&w=600&q=80' WHERE nome='Camisa Polo Clássica' AND (foto IS NULL OR foto NOT LIKE 'http%');
UPDATE produtos SET foto='https://images.unsplash.com/photo-1542272604-787c3835535d?auto=format&fit=crop&w=600&q=80' WHERE nome='Calça Jeans Slim' AND (foto IS NULL OR foto NOT LIKE 'http%');
UPDATE produtos SET foto='https://images.unsplash.com/photo-1551028719-00167b16eac5?auto=format&fit=crop&w=600&q=80' WHERE nome='Jaqueta Corta-Vento' AND (foto IS NULL OR foto NOT LIKE 'http%');
UPDATE produtos SET foto='https://images.unsplash.com/photo-1595777457583-95e059d581b8?auto=format&fit=crop&w=600&q=80' WHERE nome='Vestido Midi Floral' AND (foto IS NULL OR foto NOT LIKE 'http%');
UPDATE produtos SET foto='https://images.unsplash.com/photo-1564257631407-4deb1f99d992?auto=format&fit=crop&w=600&q=80' WHERE nome='Blusa Canelada' AND (foto IS NULL OR foto NOT LIKE 'http%');
UPDATE produtos SET foto='https://images.unsplash.com/photo-1594633312681-425c7b97ccd1?auto=format&fit=crop&w=600&q=80' WHERE nome='Calça Wide Leg Alfaiataria' AND (foto IS NULL OR foto NOT LIKE 'http%');