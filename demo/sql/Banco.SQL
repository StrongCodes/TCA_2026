CREATE DATABASE IF NOT EXISTS BancoBD;
USE BancoBD;

SET SESSION sql_mode = CONCAT(
    @@SESSION.sql_mode,
    ',STRICT_TRANS_TABLES,NO_ZERO_DATE,NO_ZERO_IN_DATE'
);


-- =========================================================
-- CLIENTE
-- =========================================================

CREATE TABLE cliente (
    id_cliente_pk INT NOT NULL AUTO_INCREMENT,
    nome_cliente VARCHAR(150) NOT NULL,
    senha_cliente VARCHAR(100) NOT NULL,
    email_cliente VARCHAR(150) NOT NULL,
    cpf_cliente VARCHAR(11) NOT NULL,

    PRIMARY KEY (id_cliente_pk)
);


-- =========================================================
-- ADMINISTRADOR
-- =========================================================

CREATE TABLE administrador (
    id_administrador_pk INT NOT NULL AUTO_INCREMENT,
    nome_administrador VARCHAR(150) NOT NULL,
    email_administrador VARCHAR(150) NOT NULL,
    senha_administrador VARCHAR(100) NOT NULL,

    PRIMARY KEY (id_administrador_pk),
    UNIQUE (email_administrador)
);


-- =========================================================
-- CARRO
-- =========================================================

CREATE TABLE carro (
    id_carro_pk INT NOT NULL AUTO_INCREMENT,
    modelo_carro VARCHAR(100) NOT NULL,
    numDeCilindros_carro INT NOT NULL,
    tipoMotor_carro ENUM(
        'Flex',
        'Gasolina',
        'Diesel',
        'Elétrico',
        'Híbrido'
    ) NOT NULL,
    potenciaMotor_carro DOUBLE NOT NULL,

    PRIMARY KEY (id_carro_pk)
);


-- =========================================================
-- DESCONTO
-- =========================================================

CREATE TABLE desconto (
    id_desconto_pk INT NOT NULL AUTO_INCREMENT,
    porcentagem_desconto DECIMAL(5,2) NOT NULL,
    data_inicio_desconto DATE NOT NULL,
    data_final_desconto DATE NOT NULL,

    PRIMARY KEY (id_desconto_pk),

    CHECK (
        porcentagem_desconto BETWEEN 0 AND 100
    )
);


-- =========================================================
-- CARRO DISPONÍVEL
-- =========================================================

CREATE TABLE Carro_Disponivel (
    id_carro_pk INT NOT NULL,
    ano_carroDisponivel INT NOT NULL,
    cor_carroDisponivel VARCHAR(50) NOT NULL,
    disponibilidade_carroDisponivel TINYINT NOT NULL,
    preco_carroDisponivel DECIMAL(12,2) NOT NULL,
    desconto_id_desconto_pk INT NULL,

    PRIMARY KEY (id_carro_pk),

    FOREIGN KEY (id_carro_pk)
        REFERENCES carro(id_carro_pk),

    FOREIGN KEY (desconto_id_desconto_pk)
        REFERENCES desconto(id_desconto_pk)
);


-- =========================================================
-- REGISTRO DE GERENCIAMENTO - CARRO
-- =========================================================

CREATE TABLE Registro_Gerenciamento_Carro (
    id_registro_pk INT NOT NULL AUTO_INCREMENT,
    tipoAcao_registro VARCHAR(50) NOT NULL,
    data_registro DATE NOT NULL,
    hora_registro TIME NOT NULL,

    carro_id_carro_pk INT NOT NULL,
    administrador_id_administrador_pk INT NOT NULL,

    PRIMARY KEY (id_registro_pk),

    FOREIGN KEY (carro_id_carro_pk)
        REFERENCES carro(id_carro_pk),

    FOREIGN KEY (administrador_id_administrador_pk)
        REFERENCES administrador(id_administrador_pk)
);


-- =========================================================
-- REGISTRO DE GERENCIAMENTO - CARRO DISPONÍVEL
-- =========================================================

CREATE TABLE Registro_Gerenciamento_Carro_Disponivel (
    id_registro_pk INT NOT NULL AUTO_INCREMENT,
    tipoAcao_registro VARCHAR(50) NOT NULL,
    data_registro DATE NOT NULL,
    hora_registro TIME NOT NULL,

    carroDisponivel_id_carro_pk INT NOT NULL,
    administrador_id_administrador_pk INT NOT NULL,

    PRIMARY KEY (id_registro_pk),

    FOREIGN KEY (carroDisponivel_id_carro_pk)
        REFERENCES Carro_Disponivel(id_carro_pk),

    FOREIGN KEY (administrador_id_administrador_pk)
        REFERENCES administrador(id_administrador_pk)
);


-- =========================================================
-- REGISTRO DE GERENCIAMENTO - DESCONTO
-- =========================================================

CREATE TABLE Registro_Gerenciamento_Desconto (
    id_registro_pk INT NOT NULL AUTO_INCREMENT,
    tipoAcao_registro VARCHAR(50) NOT NULL,
    data_registro DATE NOT NULL,
    hora_registro TIME NOT NULL,

    desconto_id_desconto_pk INT NOT NULL,
    administrador_id_administrador_pk INT NOT NULL,

    PRIMARY KEY (id_registro_pk),

    FOREIGN KEY (desconto_id_desconto_pk)
        REFERENCES desconto(id_desconto_pk),

    FOREIGN KEY (administrador_id_administrador_pk)
        REFERENCES administrador(id_administrador_pk)
);


-- =========================================================
-- COMPRA
-- =========================================================

CREATE TABLE compra (
    id_compra_pk INT NOT NULL AUTO_INCREMENT,
    data_compra DATE NOT NULL,
    hora_compra TIME NOT NULL,
    data_coleta_compra DATE NOT NULL,
    quantidadeParcelas_compra INT NOT NULL,

    cliente_id_cliente_pk INT NOT NULL,
    carro_id_carro_pk INT NOT NULL,

    PRIMARY KEY (id_compra_pk),

    FOREIGN KEY (cliente_id_cliente_pk)
        REFERENCES cliente(id_cliente_pk),

    FOREIGN KEY (carro_id_carro_pk)
        REFERENCES Carro_Disponivel(id_carro_pk)
);


-- =========================================================
-- LOCAÇÃO
-- =========================================================

CREATE TABLE locacao (
    id_locacao_pk INT NOT NULL AUTO_INCREMENT,
    data_locacao DATE NOT NULL,
    hora_locacao TIME NOT NULL,
    data_coleta_locacao DATE NOT NULL,
    quantidadeParcelas_locacao INT NOT NULL,

    cliente_id_cliente_pk INT NOT NULL,
    carro_id_carro_pk INT NOT NULL,

    PRIMARY KEY (id_locacao_pk),

    FOREIGN KEY (cliente_id_cliente_pk)
        REFERENCES cliente(id_cliente_pk),

    FOREIGN KEY (carro_id_carro_pk)
        REFERENCES Carro_Disponivel(id_carro_pk)
);


-- =========================================================
-- PARCELA
-- =========================================================

CREATE TABLE parcela (
    id_parcela_pk INT NOT NULL AUTO_INCREMENT,
    numero_parcela INT NOT NULL,
    valorTotal_parcela DECIMAL(12,2) NOT NULL,
    status_parcela ENUM(
        'Pendente',
        'Pago',
        'Atrasado'
    ) NOT NULL,
    dataVencimento_parcela DATE NOT NULL,
    dataPagamento_parcela DATE NULL,

    compra_id_compra_pk INT NULL,
    locacao_id_locacao_pk INT NULL,

    PRIMARY KEY (id_parcela_pk),

    FOREIGN KEY (compra_id_compra_pk)
        REFERENCES compra(id_compra_pk),

    FOREIGN KEY (locacao_id_locacao_pk)
        REFERENCES locacao(id_locacao_pk)
);


-- =========================================================
-- PAGAMENTO
-- =========================================================

CREATE TABLE pagamento (
    id_pagamento_pk INT NOT NULL AUTO_INCREMENT,
    tipoPagamento_pagamento ENUM(
        'Cartão',
        'Pix',
        'Boleto',
        'Dinheiro'
    ) NOT NULL,
    data_pagamento DATE NOT NULL,
    valor_pagamento DECIMAL(12,2) NOT NULL,

    parcela_id_parcela_pk INT NOT NULL,

    PRIMARY KEY (id_pagamento_pk),

    FOREIGN KEY (parcela_id_parcela_pk)
        REFERENCES parcela(id_parcela_pk)
);


-- =========================================================
-- REEMBOLSO
-- =========================================================

CREATE TABLE Reembolso (
    id_reembolso_pk INT NOT NULL AUTO_INCREMENT,
    dataSolicitacao_reembolso DATE NOT NULL,
    dataReembolso_reembolso DATE NULL,
    valor_reembolso DECIMAL(12,2) NOT NULL,

    compra_id_compra_pk INT NULL,
    locacao_id_locacao_pk INT NULL,

    PRIMARY KEY (id_reembolso_pk),

    FOREIGN KEY (compra_id_compra_pk)
        REFERENCES compra(id_compra_pk),

    FOREIGN KEY (locacao_id_locacao_pk)
        REFERENCES locacao(id_locacao_pk)
);


DELIMITER //


-- =========================================================
-- DESCONTO
-- =========================================================

CREATE TRIGGER validarDesconto
BEFORE INSERT ON desconto
FOR EACH ROW
BEGIN

    IF NEW.porcentagem_desconto < 0
       OR NEW.porcentagem_desconto > 100 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DESCONTO INVALIDO';

    END IF;

    IF NEW.data_inicio_desconto > NEW.data_final_desconto THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'PERIODO DE DESCONTO INVALIDO';

    END IF;

END //


CREATE TRIGGER atualizarDesconto
BEFORE UPDATE ON desconto
FOR EACH ROW
BEGIN

    IF NEW.porcentagem_desconto < 0
       OR NEW.porcentagem_desconto > 100 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DESCONTO INVALIDO';

    END IF;

    IF NEW.data_inicio_desconto > NEW.data_final_desconto THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'PERIODO DE DESCONTO INVALIDO';

    END IF;

END //


-- =========================================================
-- COMPRA
-- =========================================================

CREATE TRIGGER validarCompra
BEFORE INSERT ON compra
FOR EACH ROW
BEGIN

    IF NEW.quantidadeParcelas_compra <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'NUMERO DE PARCELAS INVALIDO';

    END IF;

    IF NEW.data_coleta_compra < NEW.data_compra THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE COLETA ANTERIOR A COMPRA';

    END IF;

END //


CREATE TRIGGER atualizarCompra
BEFORE UPDATE ON compra
FOR EACH ROW
BEGIN

    IF NEW.quantidadeParcelas_compra <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'NUMERO DE PARCELAS INVALIDO';

    END IF;

    IF NEW.data_coleta_compra < NEW.data_compra THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE COLETA ANTERIOR A COMPRA';

    END IF;

END //


-- =========================================================
-- LOCAÇÃO
-- =========================================================

CREATE TRIGGER validarLocacao
BEFORE INSERT ON locacao
FOR EACH ROW
BEGIN

    IF NEW.quantidadeParcelas_locacao <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'NUMERO DE PARCELAS INVALIDO';

    END IF;

    IF NEW.data_coleta_locacao < NEW.data_locacao THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE COLETA ANTERIOR A LOCACAO';

    END IF;

END //


CREATE TRIGGER atualizarLocacao
BEFORE UPDATE ON locacao
FOR EACH ROW
BEGIN

    IF NEW.quantidadeParcelas_locacao <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'NUMERO DE PARCELAS INVALIDO';

    END IF;

    IF NEW.data_coleta_locacao < NEW.data_locacao THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE COLETA ANTERIOR A LOCACAO';

    END IF;

END //


-- =========================================================
-- PARCELA
-- =========================================================

CREATE TRIGGER validarParcela
BEFORE INSERT ON parcela
FOR EACH ROW
BEGIN

    -- A parcela precisa pertencer a uma compra OU locação.

    IF (
        NEW.locacao_id_locacao_pk IS NULL
        AND NEW.compra_id_compra_pk IS NULL
    ) OR (
        NEW.locacao_id_locacao_pk IS NOT NULL
        AND NEW.compra_id_compra_pk IS NOT NULL
    ) THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'PARCELA PRECISA DE UMA ORIGEM VALIDA';

    END IF;


    -- Verifica se o pagamento possui data.

    IF NEW.status_parcela = 'Pago'
       AND NEW.dataPagamento_parcela IS NULL THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'PAGAMENTO PRECISA DE UMA DATA';

    END IF;


    -- Verifica se o valor da parcela é válido.

    IF NEW.valorTotal_parcela <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'VALOR DA PARCELA INVALIDO';

    END IF;

END //


CREATE TRIGGER atualizarParcela
BEFORE UPDATE ON parcela
FOR EACH ROW
BEGIN

    IF (
        NEW.locacao_id_locacao_pk IS NULL
        AND NEW.compra_id_compra_pk IS NULL
    ) OR (
        NEW.locacao_id_locacao_pk IS NOT NULL
        AND NEW.compra_id_compra_pk IS NOT NULL
    ) THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'PARCELA PRECISA DE UMA ORIGEM VALIDA';

    END IF;


    IF NEW.status_parcela = 'Pago'
       AND NEW.dataPagamento_parcela IS NULL THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'PAGAMENTO PRECISA DE UMA DATA';

    END IF;


    IF NEW.valorTotal_parcela <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'VALOR DA PARCELA INVALIDO';

    END IF;

END //


-- =========================================================
-- REEMBOLSO
-- =========================================================

CREATE TRIGGER validarReembolso
BEFORE INSERT ON Reembolso
FOR EACH ROW
BEGIN

    -- O reembolso precisa pertencer a uma compra OU locação.

    IF (
        NEW.compra_id_compra_pk IS NULL
        AND NEW.locacao_id_locacao_pk IS NULL
    ) OR (
        NEW.compra_id_compra_pk IS NOT NULL
        AND NEW.locacao_id_locacao_pk IS NOT NULL
    ) THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'REEMBOLSO PRECISA DE UMA ORIGEM VALIDA';

    END IF;


    -- A data do reembolso não pode ser anterior à solicitação.

    IF NEW.dataReembolso_reembolso IS NOT NULL
       AND NEW.dataReembolso_reembolso < NEW.dataSolicitacao_reembolso THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE REEMBOLSO INVALIDA';

    END IF;


    IF NEW.valor_reembolso <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'VALOR DE REEMBOLSO INVALIDO';

    END IF;

END //


CREATE TRIGGER atualizarReembolso
BEFORE UPDATE ON Reembolso
FOR EACH ROW
BEGIN

    IF (
        NEW.compra_id_compra_pk IS NULL
        AND NEW.locacao_id_locacao_pk IS NULL
    ) OR (
        NEW.compra_id_compra_pk IS NOT NULL
        AND NEW.locacao_id_locacao_pk IS NOT NULL
    ) THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'REEMBOLSO PRECISA DE UMA ORIGEM VALIDA';

    END IF;


    IF NEW.dataReembolso_reembolso IS NOT NULL
       AND NEW.dataReembolso_reembolso < NEW.dataSolicitacao_reembolso THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE REEMBOLSO INVALIDA';

    END IF;


    IF NEW.valor_reembolso <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'VALOR DE REEMBOLSO INVALIDO';

    END IF;

END //

DELIMITER ;


-- =========================================================
-- DADOS DOS CARROS
-- =========================================================


INSERT INTO cliente (
    nome_cliente,
    senha_cliente,
    email_cliente,
    cpf_cliente
) VALUES
('Miguel Lino Souza Forte', 'senha', 'miguellinosouzaforte2010@gmail.com', '12345678909'),
('pospwsowqiwdi', 'vaitomarnozoio', 'wsjwqsjiwqsjio@gmail.com', '66666666666'),
('João da Silva', 'teste', 'joao.teste@spartacus.com', '12332112321');


-- =========================================================
-- CARROS
-- =========================================================

-- IDs gerados automaticamente

INSERT INTO carro (
    modelo_carro,
    potenciaMotor_carro,
    tipoMotor_carro,
    numDeCilindros_carro
) VALUES
('Mobi', 75, 'Flex', 4),
('Argo', 107, 'Flex', 3),
('Cronos', 107, 'Flex', 3),
('Pulse', 130, 'Flex', 3),
('Fastback', 130, 'Flex', 3),
('500X', 150, 'Gasolina', 4),
('124 Spider Abarth', 170, 'Gasolina', 4),
('Pulse Abarth', 220, 'Gasolina', 5),
('Fastback Abarth', 85, 'Gasolina', 4),
('Strada', 107, 'Flex', 3),
('Toro', 185, 'Diesel', 4),
('Titano', 180, 'Diesel', 4),
('Pulse Hybrid', 130, 'Híbrido', 3),
('Fastback Hybrid', 130, 'Híbrido', 3),
('500 Hybrid', 70, 'Híbrido', 3),
('Fiorino', 86, 'Flex', 4),
('Ducato', 140, 'Diesel', 4),
('Scudo', 145, 'Diesel', 4),
('500e', 118, 'Elétrico', 0),
('E-Ulysse', 136, 'Elétrico', 0),
('E-Ducato', 122, 'Elétrico', 0);


-- =========================================================
-- DESCONTOS
-- =========================================================

-- IDs gerados automaticamente

INSERT INTO desconto (
    data_inicio_desconto,
    data_final_desconto,
    porcentagem_desconto
) VALUES
('2026-01-01', '2026-01-31', 10),
('2026-02-01', '2026-02-28', 15),
('2026-03-01', '2026-03-31', 20),
('2026-04-01', '2026-04-30', 25);


-- =========================================================
-- CARROS DISPONÍVEIS
-- =========================================================

-- IDs preservados para corresponder aos carros

INSERT INTO Carro_Disponivel (
    id_carro_pk,
    ano_carroDisponivel,
    cor_carroDisponivel,
    disponibilidade_carroDisponivel,
    preco_carroDisponivel,
    desconto_id_desconto_pk
) VALUES
(1, 2025, 'Vermelho', 1, 75000, 1),
(2, 2025, 'Vermelho', 1, 95000, 2),
(3, 2025, 'Branco', 1, 110000, 3),
(4, 2025, 'Preto', 1, 125000, 4),
(5, 2025, 'Preto', 1, 155000, NULL),
(6, 2025, 'Branco', 1, 175000, NULL),
(7, 2018, 'Cinza', 1, 220000, NULL),
(8, 1999, 'Preto', 1, 150000, NULL),
(9, 1985, 'Preto', 1, 85000, NULL),
(10, 2025, 'Branco', 1, 115000, NULL),
(11, 2025, 'Vermelho', 1, 180000, NULL),
(12, 2025, 'Preto', 1, 220000, NULL),
(13, 2025, 'Cinza', 1, 135000, NULL),
(14, 2025, 'Cinza', 1, 165000, NULL),
(15, 2025, 'Preto', 1, 120000, NULL),
(16, 2025, 'Branco', 1, 120000, NULL),
(17, 2025, 'Branco', 1, 290000, NULL),
(18, 2025, 'Branco', 1, 210000, NULL),
(19, 2025, 'Branco', 1, 215000, NULL),
(20, 2025, 'Branco', 1, 300000, NULL),
(21, 2025, 'Branco', 1, 350000, NULL);


INSERT INTO administrador
(nome_administrador, email_administrador, senha_administrador)
VALUES
('Admin Miguel', 'miguel@spartacus.com', 'senha'),
('Mariana Oliveira', 'mariana@spartacus.com', 'Mariana@123'),
('Rafael Martins', 'rafael@spartacus.com', 'Rafael@123'),
('Beatriz Santos', 'beatriz@spartacus.com', 'Beatriz@123'),
('Lucas Ferreira', 'lucas@spartacus.com', 'Lucas@123');