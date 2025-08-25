# 📦 Budega - Sistema de Gerenciamento de Vendas

Projeto desenvolvido em **Java** com integração ao **MySQL** para gerenciamento de uma loja ("Budega").  
Permite cadastrar, pesquisar, atualizar, deletar e listar **clientes, fornecedores, funcionários e produtos**, além de registrar **vendas**.

---

## 🚀 Tecnologias Utilizadas
- **Java 17+**
- **JDBC (Java Database Connectivity)**
- **MySQL 8.x**
- **Maven** (ou manualmente com `.jar` do MySQL Connector)

---

## 📂 Estrutura do Projeto
```
budega/
├── src/
│   ├── bd/
│   │   ├── dao/        # DAOs (ClienteDAO, ProdutoDAO, etc.)
│   │   ├── entities/   # Entidades (Cliente, Produto, Fornecedor, Funcionario)
│   │   ├── projeto/    # Main e Menu principal
│   │   └── config/     # Conexão com banco de dados (Connector.java)
├── README.md
└── script.sql          # Script para criar o banco de dados
```

---

## 🛠️ Configuração do Banco de Dados

Antes de rodar o projeto, crie o banco no MySQL.  

### Script SQL:
```sql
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
    data_de_entrada DATE NOT NULL,
    data_de_validade DATE NOT NULL,
    especie VARCHAR(20) NOT NULL,
    nome VARCHAR(20) NOT NULL,
    preco FLOAT NOT NULL,
    cod_fornecedor VARCHAR(20),
    FOREIGN KEY (cod_fornecedor) REFERENCES fornecedor(documento)
);

CREATE TABLE IF NOT EXISTS cliente(
    documento VARCHAR(20) PRIMARY KEY,
    nome VARCHAR(15) NOT NULL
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
```

---

## ⚙️ Configuração da Conexão
No arquivo `Connector.java`, configure suas credenciais:

```java
private static final String URL = "jdbc:mysql://localhost:3306/budega";
private static final String USER = "root";      // seu usuário MySQL
private static final String PASSWORD = "senha"; // sua senha MySQL
```

---

## ▶️ Executando o Projeto

1. Compile e rode a classe principal:
   ```bash
   javac Main.java
   java bd.projeto.Main
   ```

2. Será exibido o **menu principal**, onde você pode:
   - Gerenciar **Clientes**
   - Gerenciar **Fornecedores**
   - Gerenciar **Funcionários**
   - Gerenciar **Produtos**
   - Registrar **Vendas**

---

## 📋 Funcionalidades

✅ **Cliente**: cadastrar, pesquisar, atualizar, deletar e listar todos  
✅ **Fornecedor**: cadastrar, pesquisar, atualizar, deletar e listar todos  
✅ **Funcionário**: cadastrar, pesquisar, atualizar, deletar e listar todos  
✅ **Produto**: cadastrar, pesquisar, atualizar, deletar e listar todos  
✅ **Venda**: relacionamento N:N entre produto e cliente  

---

## 📌 Observações Importantes
- Antes de cadastrar um **produto**, é necessário já ter um **fornecedor cadastrado**.
- Datas devem ser informadas no formato **AAAA-MM-DD**.
- Caso ocorra erro de **foreign key**, verifique se os registros relacionados já existem.
