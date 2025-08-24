CREATE DATABASE IF NOT EXISTS budega;
USE budega;

CREATE TABLE IF NOT EXISTS fornecedor(
	documento VARCHAR(20) PRIMARY KEY,
    nome VARCHAR(20) NOT NULL,
    divisao VARCHAR(15) NOT NULL
);

CREATE TABLE IF NOT EXISTS funcionario(
	cpf VARCHAR(20) PRIMARY KEY,
    nome VARCHAR(20) NOT NULL,
    funcao VARCHAR(20) NOT NULL,
    divisao VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS produto(
	cod_produto INT PRIMARY KEY AUTO_INCREMENT,
    data_de_entrada date NOT NULL,
    data_de_validade date NOT NULL,
    especie VARCHAR(20) NOT NULL,
    nome VARCHAR(20) NOT NULL,
    preco FLOAT NOT NULL,
    cod_fornecedor INT,
    
    FOREIGN KEY (cod_fornecedor) REFERENCES fornecedor(documento)
);

CREATE TABLE IF NOT EXISTS cliente(
	documento VARCHAR(20) PRIMARY KEY,
    nome VARCHAR(15) NOT NULL
);

/* Tabela relacao N:N */
CREATE TABLE IF NOT EXISTS venda(
	cod_venda INT PRIMARY KEY AUTO_INCREMENT,
    cod_cliente INT NOT NULL,
    cpf_funcionario INT NOT NULL,
    
    FOREIGN KEY (cod_cliente) REFERENCES cliente(documento),
	FOREIGN KEY (cpf_funcionario) REFERENCES funcionario(cpf)
);

/* Tabela relacao N:N */
CREATE TABLE IF NOT EXISTS produto_venda(
	cod_venda INT NOT NULL,
    cod_produto INT NOT NULL,
    
    FOREIGN KEY (cod_produto) REFERENCES produto(cod_produto),
    FOREIGN KEY (cod_venda) REFERENCES venda(cod_venda)
    );