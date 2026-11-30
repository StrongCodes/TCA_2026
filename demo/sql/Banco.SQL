-- =========================================================
-- SPARTACUS - BANCO DE DADOS
-- SCRIPT CORRIGIDO
-- =========================================================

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
    cpf_cliente VARCHAR(14) NOT NULL,
    PRIMARY KEY (id_cliente_pk),
    UNIQUE (email_cliente),
    UNIQUE (cpf_cliente)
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
    potenciaMotor_carro DOUBLE NOT NULL,
    tipoMotor_carro ENUM(
        'Flex',
        'Gasolina',
        'Diesel',
        'Elétrico',
        'Híbrido'
    ) NOT NULL,
    numDeCilindros_carro INT NOT NULL,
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
    CHECK (porcentagem_desconto BETWEEN 0 AND 100),
    CHECK (data_inicio_desconto <= data_final_desconto)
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
        REFERENCES desconto(id_desconto_pk),

    CHECK (disponibilidade_carroDisponivel IN (0, 1)),
    CHECK (preco_carroDisponivel > 0)
);

-- =========================================================
-- COMPRA
-- =========================================================

CREATE TABLE compra (
    id_compra_pk INT NOT NULL AUTO_INCREMENT,
    DataAgendadaParaColeta_compra DATE NOT NULL,
    DataDeColeta_compra DATE NULL,
    HorarioAgendadoParaColeta_compra TIME NOT NULL,
    HorarioDeColeta_compra TIME NULL,
    Numero_parcelas_compra INT NOT NULL,
    cliente_id_cliente_pk INT NOT NULL,
    Carro_Disponivel_id_CarroDisponivel_pk INT NOT NULL,

    PRIMARY KEY (id_compra_pk),

    FOREIGN KEY (cliente_id_cliente_pk)
        REFERENCES cliente(id_cliente_pk),

    FOREIGN KEY (Carro_Disponivel_id_CarroDisponivel_pk)
        REFERENCES Carro_Disponivel(id_carro_pk),

    CHECK (Numero_parcelas_compra > 0)
);

-- =========================================================
-- LOCAÇÃO
-- =========================================================

CREATE TABLE locacao (
    id_locacao_pk INT NOT NULL AUTO_INCREMENT,
    DataAgendadaParaColeta_locacao DATE NOT NULL,
    DataDeColeta_locacao DATE NULL,
    HorarioAgendadoParaColeta_locacao TIME NOT NULL,
    HorarioDeColeta_locacao TIME NULL,
    Numero_parcelas_locacao INT NOT NULL,
    Periodo_locacao DOUBLE NOT NULL,
    cliente_id_cliente_pk INT NOT NULL,
    Carro_Disponivel_id_CarroDisponivel_pk INT NOT NULL,

    PRIMARY KEY (id_locacao_pk),

    FOREIGN KEY (cliente_id_cliente_pk)
        REFERENCES cliente(id_cliente_pk),

    FOREIGN KEY (Carro_Disponivel_id_CarroDisponivel_pk)
        REFERENCES Carro_Disponivel(id_carro_pk),

    CHECK (Numero_parcelas_locacao > 0),
    CHECK (Periodo_locacao > 0)
);

-- =========================================================
-- PARCELA
-- =========================================================

CREATE TABLE parcela (
    id_parcela_pk INT NOT NULL AUTO_INCREMENT,
    ValorEntrada_parcela DECIMAL(12,2) NOT NULL,
    ValorTotal_parcela DECIMAL(12,2) NOT NULL,
    DataDePagamento_parcela DATE NULL,
    HorarioDePagamento_parcela TIME NULL,
    MetodoDePagamento_parcela VARCHAR(50) NOT NULL,
    DataVencimento_parcela DATE NOT NULL,

    Status_parcela ENUM(
        'Pendente',
        'Pago',
        'Atrasado',
        'Cancelado'
    ) NOT NULL,

    locacao_id_locacao_pk INT NULL,
    compra_id_compra_pk INT NULL,

    PRIMARY KEY (id_parcela_pk),

    FOREIGN KEY (locacao_id_locacao_pk)
        REFERENCES locacao(id_locacao_pk),

    FOREIGN KEY (compra_id_compra_pk)
        REFERENCES compra(id_compra_pk),

    CONSTRAINT chk_parcela_origem CHECK (
        (
            locacao_id_locacao_pk IS NOT NULL
            AND compra_id_compra_pk IS NULL
        )
        OR
        (
            locacao_id_locacao_pk IS NULL
            AND compra_id_compra_pk IS NOT NULL
        )
    ),

    CHECK (ValorEntrada_parcela > 0),
    CHECK (ValorTotal_parcela > 0)
);

-- =========================================================
-- REEMBOLSO
-- =========================================================

CREATE TABLE Reembolso (
    id_Reembolso_pk INT NOT NULL AUTO_INCREMENT,
    Valor_Reembolso DECIMAL(12,2) NOT NULL,
    DataSoli_Reembolso DATE NOT NULL,
    HoraSoli_Reembolso TIME NOT NULL,
    Data_Reembolso DATE NULL,
    Hora_Reembolso TIME NULL,
    motivo_Reembolso VARCHAR(255) NOT NULL,
    cliente_id_cliente_pk INT NOT NULL,
    compra_id_compra_pk INT NULL,
    locacao_id_locacao_pk INT NULL,

    PRIMARY KEY (id_Reembolso_pk),

    FOREIGN KEY (cliente_id_cliente_pk)
        REFERENCES cliente(id_cliente_pk),

    FOREIGN KEY (compra_id_compra_pk)
        REFERENCES compra(id_compra_pk),

    FOREIGN KEY (locacao_id_locacao_pk)
        REFERENCES locacao(id_locacao_pk),

    CONSTRAINT chk_reembolso_origem CHECK (
        (
            compra_id_compra_pk IS NOT NULL
            AND locacao_id_locacao_pk IS NULL
        )
        OR
        (
            compra_id_compra_pk IS NULL
            AND locacao_id_locacao_pk IS NOT NULL
        )
    ),

    CHECK (Valor_Reembolso > 0)
);

-- =========================================================
-- REGISTRO DE GERENCIAMENTO DE CARROS
-- =========================================================

CREATE TABLE Registro_Gerenciamento_Carro (
    administrador_id_administrador_pk INT NOT NULL,
    carro_id_carro_pk INT NOT NULL,
    descricao_gerenciamento_carro VARCHAR(150) NOT NULL,
    data_gerenciamento_carro DATE NOT NULL,

    PRIMARY KEY (
        administrador_id_administrador_pk,
        carro_id_carro_pk
    ),

    FOREIGN KEY (administrador_id_administrador_pk)
        REFERENCES administrador(id_administrador_pk),

    FOREIGN KEY (carro_id_carro_pk)
        REFERENCES carro(id_carro_pk)
);

-- =========================================================
-- REGISTRO DE GERENCIAMENTO DE CARROS DISPONÍVEIS
-- =========================================================

CREATE TABLE Registro_Gerenciamento_Carro_Disponivel (
    administrador_id_administrador_pk INT NOT NULL,
    Carro_Disponivel_id_CarroDisponivel_pk INT NOT NULL,
    descricao_gerenciamento_carro VARCHAR(150) NOT NULL,
    data_gerenciamento_carro DATE NOT NULL,

    PRIMARY KEY (
        administrador_id_administrador_pk,
        Carro_Disponivel_id_CarroDisponivel_pk
    ),

    FOREIGN KEY (administrador_id_administrador_pk)
        REFERENCES administrador(id_administrador_pk),

    FOREIGN KEY (Carro_Disponivel_id_CarroDisponivel_pk)
        REFERENCES Carro_Disponivel(id_carro_pk)
);

-- =========================================================
-- REGISTRO DE GERENCIAMENTO DE DESCONTOS
-- =========================================================

CREATE TABLE Registro_Gerenciamento_Desconto (
    administrador_id_administrador_pk INT NOT NULL,
    desconto_id_desconto_pk INT NOT NULL,
    descricao_gerenciamento_carro VARCHAR(150) NOT NULL,
    data_gerenciamento_carro DATE NOT NULL,

    PRIMARY KEY (
        administrador_id_administrador_pk,
        desconto_id_desconto_pk
    ),

    FOREIGN KEY (administrador_id_administrador_pk)
        REFERENCES administrador(id_administrador_pk),

    FOREIGN KEY (desconto_id_desconto_pk)
        REFERENCES desconto(id_desconto_pk)
);

-- =========================================================
-- TRIGGERS
-- =========================================================

DELIMITER //

-- VALIDAR DESCONTO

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

-- VALIDAR COMPRA

CREATE TRIGGER validarCompra
BEFORE INSERT ON compra
FOR EACH ROW
BEGIN
    IF NEW.Numero_parcelas_compra <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'NUMERO DE PARCELAS INVALIDO';

    END IF;

    IF NEW.DataDeColeta_compra IS NOT NULL
       AND NEW.DataDeColeta_compra < NEW.DataAgendadaParaColeta_compra THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE COLETA ANTERIOR AO AGENDAMENTO';

    END IF;
END //

CREATE TRIGGER atualizarCompra
BEFORE UPDATE ON compra
FOR EACH ROW
BEGIN
    IF NEW.Numero_parcelas_compra <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'NUMERO DE PARCELAS INVALIDO';

    END IF;

    IF NEW.DataDeColeta_compra IS NOT NULL
       AND NEW.DataDeColeta_compra < NEW.DataAgendadaParaColeta_compra THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE COLETA ANTERIOR AO AGENDAMENTO';

    END IF;
END //

-- VALIDAR LOCAÇÃO

CREATE TRIGGER validarLocacao
BEFORE INSERT ON locacao
FOR EACH ROW
BEGIN
    IF NEW.Numero_parcelas_locacao <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'NUMERO DE PARCELAS INVALIDO';

    END IF;

    IF NEW.DataDeColeta_locacao IS NOT NULL
       AND NEW.DataDeColeta_locacao < NEW.DataAgendadaParaColeta_locacao THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE COLETA ANTERIOR AO AGENDAMENTO';

    END IF;
END //

CREATE TRIGGER atualizarLocacao
BEFORE UPDATE ON locacao
FOR EACH ROW
BEGIN
    IF NEW.Numero_parcelas_locacao <= 0 THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'NUMERO DE PARCELAS INVALIDO';

    END IF;

    IF NEW.DataDeColeta_locacao IS NOT NULL
       AND NEW.DataDeColeta_locacao < NEW.DataAgendadaParaColeta_locacao THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE COLETA ANTERIOR AO AGENDAMENTO';

    END IF;
END //

-- VALIDAR PARCELA

CREATE TRIGGER validarParcela
BEFORE INSERT ON parcela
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

    IF NEW.Status_parcela = 'Pago'
       AND NEW.DataDePagamento_parcela IS NULL THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'PAGAMENTO PRECISA DE UMA DATA';

    END IF;

    SET NEW.ValorTotal_parcela = NEW.ValorEntrada_parcela;

    IF NEW.Status_parcela = 'Pago' THEN

        IF NEW.DataDePagamento_parcela <= NEW.DataVencimento_parcela THEN

            SET NEW.ValorTotal_parcela = ROUND(
                NEW.ValorEntrada_parcela * 0.95, 2
            );

        ELSE

            SET NEW.ValorTotal_parcela = ROUND(
                NEW.ValorEntrada_parcela * (
                    1 + 0.02 + (
                        0.00033 * DATEDIFF(
                            NEW.DataDePagamento_parcela,
                            NEW.DataVencimento_parcela
                        )
                    )
                ), 2
            );

        END IF;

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

    IF NEW.Status_parcela = 'Pago'
       AND NEW.DataDePagamento_parcela IS NULL THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'PAGAMENTO PRECISA DE UMA DATA';

    END IF;

    SET NEW.ValorTotal_parcela = NEW.ValorEntrada_parcela;

    IF NEW.Status_parcela = 'Pago' THEN

        IF NEW.DataDePagamento_parcela <= NEW.DataVencimento_parcela THEN

            SET NEW.ValorTotal_parcela = ROUND(
                NEW.ValorEntrada_parcela * 0.95, 2
            );

        ELSE

            SET NEW.ValorTotal_parcela = ROUND(
                NEW.ValorEntrada_parcela * (
                    1 + 0.02 + (
                        0.00033 * DATEDIFF(
                            NEW.DataDePagamento_parcela,
                            NEW.DataVencimento_parcela
                        )
                    )
                ), 2
            );

        END IF;

    END IF;
END //

-- VALIDAR REEMBOLSO

CREATE TRIGGER validarReembolso
BEFORE INSERT ON Reembolso
FOR EACH ROW
BEGIN
    IF NEW.Data_Reembolso IS NOT NULL
       AND NEW.Data_Reembolso < NEW.DataSoli_Reembolso THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE REEMBOLSO INVALIDA';

    END IF;
END //

CREATE TRIGGER atualizarReembolso
BEFORE UPDATE ON Reembolso
FOR EACH ROW
BEGIN
    IF NEW.Data_Reembolso IS NOT NULL
       AND NEW.Data_Reembolso < NEW.DataSoli_Reembolso THEN

        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'DATA DE REEMBOLSO INVALIDA';

    END IF;
END //

DELIMITER ;

-- =========================================================
-- DADOS INICIAIS
-- =========================================================

-- CLIENTES

INSERT INTO cliente (
    nome_cliente,
    senha_cliente,
    email_cliente,
    cpf_cliente
) VALUES
('Miguel Lino Souza Forte', 'senha',
 'miguellinosouzaforte2010@gmail.com', '12345678909'),

('pospwsowqiwdi', 'vaitomarnozoio',
 'wsjwqsjiwqsjio@gmail.com', '66666666666'),

('João da Silva', 'teste',
 'joao.teste@spartacus.com', '12332112321');

-- CARROS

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

-- DESCONTOS

INSERT INTO desconto (
    data_inicio_desconto,
    data_final_desconto,
    porcentagem_desconto
) VALUES
('2026-01-01', '2026-01-31', 10),
('2026-02-01', '2026-02-28', 15),
('2026-03-01', '2026-03-31', 20),
('2026-04-01', '2026-04-30', 25);

-- CARROS DISPONÍVEIS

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

-- ADMINISTRADORES

INSERT INTO administrador (
    nome_administrador,
    email_administrador,
    senha_administrador
) VALUES
('Admin Miguel', 'miguel@spartacus.com', 'senha'),
('Mariana Oliveira', 'mariana@spartacus.com', 'Mariana@123'),
('Rafael Martins', 'rafael@spartacus.com', 'Rafael@123'),
('Beatriz Santos', 'beatriz@spartacus.com', 'Beatriz@123'),
('Lucas Ferreira', 'lucas@spartacus.com', 'Lucas@123');