package bd.projeto;

import java.util.List;
import java.util.Scanner;

import bd.dao.ClienteDAO;
import bd.dao.FornecedorDAO;
import bd.dao.FuncionarioDAO;
import bd.dao.ProdutoDAO;
import bd.entities.Cliente;
import bd.entities.Fornecedor;
import bd.entities.Funcionario;
import bd.entities.Produto;
import bd.entities.Especie;

import java.sql.SQLException;
import java.time.LocalDate;

public class Menu {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws SQLException {
        ClienteDAO clienteDAO = new ClienteDAO();
        FornecedorDAO fornecedorDAO = new FornecedorDAO();
        FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
        ProdutoDAO produtoDAO = new ProdutoDAO();

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===== MENU BUDEGA =====");
            System.out.println("1 - Gerenciar Clientes");
            System.out.println("2 - Gerenciar Fornecedores");
            System.out.println("3 - Gerenciar Funcionários");
            System.out.println("4 - Gerenciar Produtos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1 -> menuCliente(clienteDAO);
                case 2 -> menuFornecedor(fornecedorDAO);
                case 3 -> menuFuncionario(funcionarioDAO);
                case 4 -> menuProduto(produtoDAO);
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private static void menuCliente(ClienteDAO clienteDAO) {
        System.out.println("\n--- Clientes ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Pesquisar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Deletar");
        System.out.print("Escolha: ");
        int opc = Integer.parseInt(sc.nextLine());

        switch (opc) {
            case 1 -> {
                System.out.print("Documento: ");
                String doc = sc.nextLine();
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                clienteDAO.salvar(new Cliente(doc, nome));
                System.out.println("Cliente cadastrado!");
            }
            case 2 -> {
                System.out.print("Documento para pesquisar: ");
                String doc = sc.nextLine();
                List<Cliente> clientes = clienteDAO.pesquisar(new Cliente(doc, ""));
                clientes.forEach(c -> System.out.println(c.getDocumento() + " - " + c.getNome()));
            }
            case 3 -> {
                System.out.print("Documento do cliente: ");
                String doc = sc.nextLine();
                System.out.print("Novo nome: ");
                String nome = sc.nextLine();
                clienteDAO.atualizar(new Cliente(doc, nome));
                System.out.println("Cliente atualizado!");
            }
            case 4 -> {
                System.out.print("Documento do cliente: ");
                String doc = sc.nextLine();
                clienteDAO.deletar(new Cliente(doc, ""));
                System.out.println("Cliente deletado!");
            }
        }
    }

    private static void menuFornecedor(FornecedorDAO fornecedorDAO) {
        System.out.println("\n--- Fornecedores ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Pesquisar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Deletar");
        System.out.print("Escolha: ");
        int opc = Integer.parseInt(sc.nextLine());

        switch (opc) {
            case 1 -> {
                System.out.print("Documento: ");
                String doc = sc.nextLine();
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Divisão: ");
                String divisao = sc.nextLine();
                fornecedorDAO.salvar(new Fornecedor(doc, nome, divisao));
                System.out.println("Fornecedor cadastrado!");
            }
            case 2 -> {
                System.out.print("Nome ou Documento: ");
                String chave = sc.nextLine();
                List<Fornecedor> fornecedores = fornecedorDAO.pesquisar(new Fornecedor(chave, chave, ""));
                fornecedores.forEach(f -> System.out.println(f.getDocumento() + " - " + f.getNome() + " - " + f.getDivisao()));
            }
            case 3 -> {
                System.out.print("Documento: ");
                String doc = sc.nextLine();
                System.out.print("Novo Nome: ");
                String nome = sc.nextLine();
                System.out.print("Nova Divisão: ");
                String divisao = sc.nextLine();
                fornecedorDAO.atualizar(new Fornecedor(doc, nome, divisao));
                System.out.println("Fornecedor atualizado!");
            }
            case 4 -> {
                System.out.print("Documento: ");
                String doc = sc.nextLine();
                fornecedorDAO.deletar(new Fornecedor(doc, "", ""));
                System.out.println("Fornecedor deletado!");
            }
        }
    }

    private static void menuFuncionario(FuncionarioDAO funcionarioDAO) throws SQLException {
        System.out.println("\n--- Funcionários ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Pesquisar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Deletar");
        System.out.print("Escolha: ");
        int opc = Integer.parseInt(sc.nextLine());

        switch (opc) {
            case 1 -> {
                System.out.print("CPF: ");
                String cpf = sc.nextLine();
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Função: ");
                String funcao = sc.nextLine();
                System.out.print("Divisão: ");
                String divisao = sc.nextLine();
                funcionarioDAO.salvar(new Funcionario(cpf, nome, funcao, divisao));
                System.out.println("Funcionário cadastrado!");
            }
            case 2 -> {
                System.out.print("CPF: ");
                String cpf = sc.nextLine();
                List<Funcionario> funcionarios = funcionarioDAO.pesquisar(new Funcionario(cpf, "", "", ""));
                funcionarios.forEach(f -> System.out.println(f.getCpf() + " - " + f.getNome()));
            }
            case 3 -> {
                System.out.print("CPF: ");
                String cpf = sc.nextLine();
                System.out.print("Novo Nome: ");
                String nome = sc.nextLine();
                System.out.print("Nova Função: ");
                String funcao = sc.nextLine();
                System.out.print("Nova Divisão: ");
                String divisao = sc.nextLine();
                funcionarioDAO.atualizar(new Funcionario(cpf, nome, funcao, divisao));
                System.out.println("Funcionário atualizado!");
            }
            case 4 -> {
                System.out.print("CPF: ");
                String cpf = sc.nextLine();
                funcionarioDAO.deletar(new Funcionario(cpf, "", "", ""));
                System.out.println("Funcionário deletado!");
            }
        }
    }

    private static void menuProduto(ProdutoDAO produtoDAO) {
        System.out.println("\n--- Produtos ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Pesquisar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Deletar");
        System.out.print("Escolha: ");
        int opc = Integer.parseInt(sc.nextLine());

        switch (opc) {
            case 1 -> {
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Especie (Alimento, Bebida, Eletronico, Vestimenta, Utensilio): ");
                String especieStr = sc.nextLine();
                Especie especie = Especie.fromString(especieStr);
                System.out.print("Preço: ");
                float preco = Float.parseFloat(sc.nextLine());
                System.out.print("Validade (AAAA-MM-DD): ");
                LocalDate validade = LocalDate.parse(sc.nextLine());
                System.out.print("Fornecedor (documento): ");
                int codFornecedor = Integer.parseInt(sc.nextLine());

                Produto produto = new Produto(LocalDate.now(), validade, especie, nome, preco, codFornecedor);
                produtoDAO.salvar(produto);
                System.out.println("Produto cadastrado!");
            }
            case 2 -> {
                System.out.print("Nome para pesquisar: ");
                String nome = sc.nextLine();
                List<Produto> produtos = produtoDAO.pesquisar(new Produto(LocalDate.now(), LocalDate.now().plusDays(1), Especie.ALIMENTO, nome, 0, 0));
                produtos.forEach(p -> System.out.println(p.getNome() + " - " + p.getEspecie() + " - R$" + p.getPreco()));
            }
            case 3 -> {
                System.out.print("Nome do produto: ");
                String nome = sc.nextLine();
                System.out.print("Novo preço: ");
                float preco = Float.parseFloat(sc.nextLine());
                Produto p = new Produto(LocalDate.now(), LocalDate.now().plusDays(30), Especie.ALIMENTO, nome, preco, 0);
                produtoDAO.atualizar(p);
                System.out.println("Produto atualizado!");
            }
            case 4 -> {
                System.out.print("Nome do produto: ");
                String nome = sc.nextLine();
                produtoDAO.deletar(new Produto(LocalDate.now(), LocalDate.now().plusDays(1), Especie.ALIMENTO, nome, 0, 0));
                System.out.println("Produto deletado!");
            }
        }
    }
}
