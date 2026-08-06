-- Schema do Sistema de Gestão de Estoque e Vendas
-- Banco: PostgreSQL
--
-- Como usar:
--   1. Crie o banco antes de rodar este script:
--        CREATE DATABASE loja_db;
--   2. Conecte nele e rode este arquivo inteiro.

CREATE TABLE cliente (
                         id SERIAL PRIMARY KEY,
                         nome VARCHAR(100) NOT NULL,
                         cpf VARCHAR(14) NOT NULL UNIQUE,
                         email VARCHAR(100),
                         telefone VARCHAR(11),
                         criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE produto (
                         id SERIAL PRIMARY KEY,
                         nome VARCHAR(100) NOT NULL,
                         descricao VARCHAR(100),
                         preco DECIMAL(10,2) NOT NULL CHECK (preco > 0),
                         quantidade_estoque INT NOT NULL CHECK (quantidade_estoque >= 0),
                         criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE venda (
                       id SERIAL PRIMARY KEY,
                       cliente_id INT NOT NULL,
                       data_venda TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       valor_total DECIMAL(10,2) NOT NULL CHECK (valor_total >= 0),
                       FOREIGN KEY (cliente_id) REFERENCES cliente(id)
);

CREATE TABLE item_venda (
                            id SERIAL PRIMARY KEY,
                            venda_id INT NOT NULL,
                            produto_id INT NOT NULL,
                            quantidade INT NOT NULL CHECK (quantidade >= 1),
                            preco_unitario DECIMAL(10,2) NOT NULL CHECK (preco_unitario > 0),
                            FOREIGN KEY (venda_id) REFERENCES venda(id),
                            FOREIGN KEY (produto_id) REFERENCES produto(id)
);