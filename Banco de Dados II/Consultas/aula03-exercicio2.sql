CREATE DATABASE IF NOT EXISTS loja_bd2;
USE loja_bd2;

DROP TABLE IF EXISTS log_produto;
DROP TABLE IF EXISTS item_venda;
DROP TABLE IF EXISTS venda;
DROP TABLE IF EXISTS produto;

CREATE TABLE produto (
    id_produto INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    preco DECIMAL(10,2) NOT NULL,
    estoque INT NOT NULL
);

CREATE TABLE venda (
    id_venda INT AUTO_INCREMENT PRIMARY KEY,
    data_venda DATETIME NOT NULL,
    valor_total DECIMAL(10,2) NOT NULL
);

CREATE TABLE item_venda (
    id_item INT AUTO_INCREMENT PRIMARY KEY,
    id_venda INT NOT NULL,
    id_produto INT NOT NULL,
    quantidade INT NOT NULL,
    valor_unitario DECIMAL(10,2) NOT NULL,
    valor_total DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (id_venda) REFERENCES venda(id_venda),
    FOREIGN KEY (id_produto) REFERENCES produto(id_produto)
);

CREATE TABLE log_produto (
    id_log INT AUTO_INCREMENT PRIMARY KEY,
    id_produto INT,
    nome_produto VARCHAR(100),
    acao VARCHAR(50),
    descricao VARCHAR(255),
    data_log DATETIME
);

INSERT INTO produto (nome, categoria, preco, estoque) VALUES
('Mouse', 'Informática', 50.00, 10),
('Teclado', 'Informática', 120.00, 5),
('Monitor', 'Informática', 800.00, 3),
('Cabo HDMI', 'Acessórios', 35.00, 20),
('Cadeira Gamer', 'Móveis', 950.00, 2),
('Mesa para Computador', 'Móveis', 400.00, 4);

-- =====================================================
-- QUESTÃO 1
-- Function para calcular o total de um item
-- Crie aqui a function calcular_total_item.
-- =====================================================

-- Escreva sua resposta abaixo:
DELIMITER $$
CREATE FUNCTION fc_calcular_total_item(preco DOUBLE, qtd INT) RETURNS DOUBLE
BEGIN
	DECLARE total DOUBLE;
	SET total = preco * qtd;
	RETURN total;
END 
$$
DELIMITER ;
	
-- Teste sugerido:
-- SELECT fc_calcular_total_item(50.00, 3) AS total;

-- Para excluir a função acima	
-- DROP FUNCTION fc_calcular_total_item;	


-- =====================================================
-- QUESTÃO 2
-- Function para classificar o estoque
-- Crie aqui a function classificar_estoque.
-- =====================================================

-- Escreva sua resposta abaixo:
DELIMITER $$
CREATE FUNCTION fc_classificar_estoque(qtd INT) RETURNS VARCHAR(100)
DETERMINISTIC
BEGIN
	DECLARE texto VARCHAR(100);
	IF qtd <= 0 THEN
		SET texto = 'Produto SEM estoque';
	ELSEIF qtd <= 5 THEN
		SET texto = 'Produto com POUCO estoque';
	ELSE
		SET texto = 'Produto com MUITO estoque';
	END IF;
	RETURN texto;
END	
$$
DELIMITER ;

-- Teste sugerido:
-- SELECT 
--    nome,
--    estoque,
--    fc_classificar_estoque(estoque) AS situacao_estoque
-- FROM produto;

-- Para excluir a função acima
-- DROP FUNCTION fc_classificar_estoque;

-- =====================================================
-- QUESTÃO 3
-- Procedure para repor estoque
-- Crie aqui a procedure repor_estoque.
-- =====================================================

-- Escreva sua resposta abaixo:
DELIMITER $$
CREATE PROCEDURE sp_repor_estoque(IN id INT, IN qtd INT)
BEGIN
	UPDATE produto
	SET estoque = estoque + qtd
	WHERE id_produto = id;
END
$$
DELIMITER ;

-- Teste sugerido:
-- CALL sp_repor_estoque(1, 5);
--
-- SELECT * 
-- FROM produto 
-- WHERE id_produto = 1;

-- Para excluir a procedure acima
-- DROP PROCEDURE sp_repor_estoque


-- =====================================================
-- QUESTÃO 4
-- Procedure para registrar uma venda
-- Crie aqui a procedure registrar_venda.
-- =====================================================

-- Escreva sua resposta abaixo:
DELIMITER $$
CREATE PROCEDURE sp_registrar_venda(IN id INT, IN qtd INT)
BEGIN
	DECLARE precoUnit DOUBLE;
	DECLARE precoFinal DOUBLE;
	SET precoUnit = (SELECT preco FROM produto WHERE id_produto = id);
	SET precoFinal = precoUnit * qtd;
	INSERT INTO venda (data_venda, valor_total)
		VALUES (NOW(),precoFinal);
	INSERT INTO item_venda(id_venda, id_produto, quantidade, valor_unitario, valor_total)
		VALUES (LAST_INSERT_ID(),id,qtd,precoUnit,precoFinal);
	UPDATE produto
	SET estoque = estoque - qtd
	WHERE id_produto = id;
END
$$

-- Teste sugerido:
-- CALL sp_registrar_venda(1, 2);
--
-- SELECT * FROM venda;
-- SELECT * FROM item_venda;
-- SELECT * FROM produto;
-- 
-- Para excluir a procedure acima
-- DROP PROCEDURE sp_registrar_venda

-- =====================================================
-- QUESTÃO 5
-- View de produtos com estoque baixo
-- Crie aqui a view vw_produtos_estoque_baixo.
-- =====================================================

-- Escreva sua resposta abaixo:

DELIMITER $$
CREATE VIEW vw_produtos_estoque_baixo
AS
	SELECT *
	FROM produto
	WHERE estoque <= 5;
$$
DELIMITER ;

-- Teste sugerido:
-- SELECT * 
-- FROM vw_produtos_estoque_baixo;

-- Para excluir a VIEW acima
-- DROP VIEW vw_produtos_estoque_baixo;

-- =====================================================
-- QUESTÃO 6
-- Trigger para impedir estoque negativo
-- Crie aqui a trigger tg_impedir_estoque_negativo.
-- =====================================================

-- Escreva sua resposta abaixo:

DELIMITER $$
CREATE TRIGGER tg_impedir_estoque_negativo
BEFORE UPDATE ON produto
FOR EACH ROW
BEGIN
	IF NEW.estoque < 0 THEN
	SIGNAL SQLSTATE '45000';
	END IF;
END
$$
DELIMITER ;

-- Teste sugerido:
-- UPDATE produto
-- SET estoque = estoque + 1
-- WHERE id_produto = 1;
-- 
-- SELECT * 
-- FROM produto 
-- WHERE id_produto = 1;

-- Para excluir o TRIGGER
-- DROP TRIGGER tg_impedir_estoque_negativo
