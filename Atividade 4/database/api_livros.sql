-- Script do banco de dados da API de Gestao de Livros (MySQL 8)
-- Executar no MySQL/phpMyAdmin antes de subir a API (ou deixar a API criar as tabelas sozinha).

CREATE DATABASE IF NOT EXISTS api_livros
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE api_livros;

CREATE TABLE IF NOT EXISTS autor (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    nome          VARCHAR(100) NOT NULL,
    email         VARCHAR(100) NOT NULL,
    nacionalidade VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS editora (
    id     INT AUTO_INCREMENT PRIMARY KEY,
    nome   VARCHAR(100) NOT NULL,
    email  VARCHAR(100) NOT NULL,
    cidade VARCHAR(60),
    estado VARCHAR(2)
);

CREATE TABLE IF NOT EXISTS livro (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    titulo           VARCHAR(150)   NOT NULL,
    isbn             VARCHAR(20)    NOT NULL UNIQUE,
    preco_de_custo   DECIMAL(10, 2) NOT NULL,
    preco_de_venda   DECIMAL(10, 2) NOT NULL,
    margem_de_lucro  DECIMAL(5, 2)  NOT NULL,
    data_de_cadastro DATE           NOT NULL,
    status           VARCHAR(20)    NOT NULL,
    autor_id         INT            NOT NULL,
    editora_id       INT            NOT NULL,
    CONSTRAINT ck_livro_status CHECK (status IN ('DISPONIVEL', 'ESGOTADO', 'BLOQUEADO')),
    CONSTRAINT fk_livro_autor   FOREIGN KEY (autor_id)   REFERENCES autor (id),
    CONSTRAINT fk_livro_editora FOREIGN KEY (editora_id) REFERENCES editora (id)
);

-- Dados de exemplo (opcional)
INSERT INTO autor (nome, email, nacionalidade) VALUES
    ('Machado de Assis', 'machado@exemplo.com', 'Brasileira'),
    ('Clarice Lispector', 'clarice@exemplo.com', 'Brasileira');

INSERT INTO editora (nome, email, cidade, estado) VALUES
    ('Companhia das Letras', 'contato@companhiadasletras.com.br', 'São Paulo', 'SP'),
    ('Editora Rocco', 'contato@rocco.com.br', 'Rio de Janeiro', 'RJ');

-- preco_de_venda = preco_de_custo * (1 + margem_de_lucro / 100)
INSERT INTO livro (titulo, isbn, preco_de_custo, preco_de_venda, margem_de_lucro, data_de_cadastro, status, autor_id, editora_id) VALUES
    ('Dom Casmurro', '9788535910667', 30.00, 45.00, 50.00, CURRENT_DATE, 'DISPONIVEL', 1, 1),
    ('A Hora da Estrela', '9788532508126', 25.00, 32.50, 30.00, CURRENT_DATE, 'ESGOTADO', 2, 2);
