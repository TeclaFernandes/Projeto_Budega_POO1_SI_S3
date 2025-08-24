/* DROP DATABASE budega; */

CREATE DATABASE IF NOT EXISTS budega;
USE budega;

CREATE TABLE IF NOT EXISTS fornecedor(
    documento VARCHAR(20) PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    divisao VARCHAR(30) NOT NULL
);

CREATE TABLE IF NOT EXISTS funcionario(
    cpf VARCHAR(20) PRIMARY KEY,
    nome VARCHAR(50) NOT NULL,
    funcao VARCHAR(30) NOT NULL,
    divisao VARCHAR(30) NOT NULL
);

CREATE TABLE IF NOT EXISTS produto(
    cod_produto INT PRIMARY KEY AUTO_INCREMENT,
    data_de_entrada DATE NOT NULL,
    data_de_validade DATE NOT NULL,
    especie VARCHAR(30) NOT NULL,
    nome VARCHAR(50) NOT NULL,
    preco DECIMAL(10,2) NOT NULL,
    cod_fornecedor VARCHAR(20),
    
    FOREIGN KEY (cod_fornecedor) REFERENCES fornecedor(documento)
);

CREATE TABLE IF NOT EXISTS cliente(
    documento VARCHAR(20) PRIMARY KEY,
    nome VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS venda(
    cod_venda INT PRIMARY KEY AUTO_INCREMENT,
    cod_cliente VARCHAR(20) NOT NULL,
    cpf_funcionario VARCHAR(20) NOT NULL,
    
    FOREIGN KEY (cod_cliente) REFERENCES cliente(documento),
    FOREIGN KEY (cpf_funcionario) REFERENCES funcionario(cpf)
);

CREATE TABLE IF NOT EXISTS produto_venda(
    cod_venda INT NOT NULL,
    cod_produto INT NOT NULL,
    
    FOREIGN KEY (cod_produto) REFERENCES produto(cod_produto),
    FOREIGN KEY (cod_venda) REFERENCES venda(cod_venda)
);  