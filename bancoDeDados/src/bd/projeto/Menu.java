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
import java.time.format.DateTimeParseException;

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
            opcao = lerInt("Escolha: ");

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

    // ---------------- Métodos de leitura com tratamento ----------------
    private static int lerInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠ Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static float lerFloat(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Float.parseFloat(sc.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("⚠ Valor inválido. Digite um número (use . ou , para separar decimais).");
            }
        }
    }

    private static LocalDate lerData(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return LocalDate.parse(sc.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("⚠ Data inválida. Use o formato AAAA-MM-DD.");
            }
        }
    }

    private static String lerString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    // ----- MENU CLIENTE -----
    private static void menuCliente(ClienteDAO clienteDAO) {
        System.out.println("\n--- Clientes ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Pesquisar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Deletar");
        System.out.println("5 - Listar todos");
        int opc = lerInt("Escolha: ");

        try {
            switch (opc) {
                case 1 -> {
                    String doc = lerString("Documento: ");
                    String nome = lerString("Nome: ");
                    clienteDAO.salvar(new Cliente(doc, nome));
                    System.out.println("Cliente cadastrado!");
                }
                case 2 -> {
                    String doc = lerString("Documento para pesquisar: ");
                    List<Cliente> clientes = clienteDAO.pesquisar(new Cliente(doc, ""));
                    System.out.printf("%-20s %-30s%n", "DOCUMENTO", "NOME");
                    clientes.forEach(c -> System.out.printf("%-20s %-30s%n", c.getDocumento(), c.getNome()));
                }
                case 3 -> {
                    String doc = lerString("Documento do cliente: ");
                    String nome = lerString("Novo nome: ");
                    clienteDAO.atualizar(new Cliente(doc, nome));
                    System.out.println("Cliente atualizado!");
                }
                case 4 -> {
                    String doc = lerString("Documento do cliente: ");
                    clienteDAO.deletar(new Cliente(doc, ""));
                    System.out.println("Cliente deletado!");
                }
                case 5 -> {
                    List<Cliente> clientes = clienteDAO.listarTodos();
                    System.out.printf("%-20s %-30s%n", "DOCUMENTO", "NOME");
                    clientes.forEach(c -> System.out.printf("%-20s %-30s%n", c.getDocumento(), c.getNome()));
                }
                default -> System.out.println("Opção inválida!");
            }
        } catch (Exception e) {
            System.out.println("⚠ Erro ao executar operação de cliente: " + e.getMessage());
        }
    }

    // ----- MENU FORNECEDOR -----
    private static void menuFornecedor(FornecedorDAO fornecedorDAO) {
        System.out.println("\n--- Fornecedores ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Pesquisar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Deletar");
        System.out.println("5 - Listar todos");
        int opc = lerInt("Escolha: ");

        try {
            switch (opc) {
                case 1 -> {
                    String doc = lerString("Documento: ");
                    String nome = lerString("Nome: ");
                    String divisao = lerString("Divisão: ");
                    fornecedorDAO.salvar(new Fornecedor(doc, nome, divisao));
                    System.out.println("Fornecedor cadastrado!");
                }
                case 2 -> {
                    String chave = lerString("Nome ou Documento: ");
                    List<Fornecedor> fornecedores = fornecedorDAO.pesquisar(new Fornecedor(chave, chave, ""));
                    System.out.printf("%-20s %-30s %-20s%n", "DOCUMENTO", "NOME", "DIVISÃO");
                    fornecedores.forEach(f -> System.out.printf("%-20s %-30s %-20s%n", f.getDocumento(), f.getNome(), f.getDivisao()));
                }
                case 3 -> {
                    String doc = lerString("Documento: ");
                    String nome = lerString("Novo Nome: ");
                    String divisao = lerString("Nova Divisão: ");
                    fornecedorDAO.atualizar(new Fornecedor(doc, nome, divisao));
                    System.out.println("Fornecedor atualizado!");
                }
                case 4 -> {
                    String doc = lerString("Documento: ");
                    fornecedorDAO.deletar(new Fornecedor(doc, "", ""));
                    System.out.println("Fornecedor deletado!");
                }
                case 5 -> {
                    List<Fornecedor> fornecedores = fornecedorDAO.listarTodos();
                    System.out.printf("%-20s %-30s %-20s%n", "DOCUMENTO", "NOME", "DIVISÃO");
                    fornecedores.forEach(f -> System.out.printf("%-20s %-30s %-20s%n", f.getDocumento(), f.getNome(), f.getDivisao()));
                }
                default -> System.out.println("Opção inválida!");
            }
        } catch (Exception e) {
            System.out.println("⚠ Erro ao executar operação de fornecedor: " + e.getMessage());
        }
    }

    // ----- MENU FUNCIONÁRIO -----
    private static void menuFuncionario(FuncionarioDAO funcionarioDAO) {
        System.out.println("\n--- Funcionários ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Pesquisar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Deletar");
        System.out.println("5 - Listar todos");
        int opc = lerInt("Escolha: ");

        try {
            switch (opc) {
                case 1 -> {
                    String cpf = lerString("CPF: ");
                    String nome = lerString("Nome: ");
                    String funcao = lerString("Função: ");
                    String divisao = lerString("Divisão: ");
                    funcionarioDAO.salvar(new Funcionario(cpf, nome, funcao, divisao));
                    System.out.println("Funcionário cadastrado!");
                }
                case 2 -> {
                    String cpf = lerString("CPF: ");
                    List<Funcionario> funcionarios = funcionarioDAO.pesquisar(new Funcionario(cpf, "", "", ""));
                    System.out.printf("%-15s %-25s %-20s %-20s%n", "CPF", "NOME", "FUNÇÃO", "DIVISÃO");
                    funcionarios.forEach(f -> System.out.printf("%-15s %-25s %-20s %-20s%n", f.getCpf(), f.getNome(), f.getFuncao(), f.getDivisao()));
                }
                case 3 -> {
                    String cpf = lerString("CPF: ");
                    String nome = lerString("Novo Nome: ");
                    String funcao = lerString("Nova Função: ");
                    String divisao = lerString("Nova Divisão: ");
                    funcionarioDAO.atualizar(new Funcionario(cpf, nome, funcao, divisao));
                    System.out.println("Funcionário atualizado!");
                }
                case 4 -> {
                    String cpf = lerString("CPF: ");
                    funcionarioDAO.deletar(new Funcionario(cpf, "", "", ""));
                    System.out.println("Funcionário deletado!");
                }
                case 5 -> {
                    List<Funcionario> funcionarios = funcionarioDAO.listarTodos();
                    System.out.printf("%-15s %-25s %-20s %-20s%n", "CPF", "NOME", "FUNÇÃO", "DIVISÃO");
                    funcionarios.forEach(f -> System.out.printf("%-15s %-25s %-20s %-20s%n", f.getCpf(), f.getNome(), f.getFuncao(), f.getDivisao()));
                }
                default -> System.out.println("Opção inválida!");
            }
        } catch (Exception e) {
            System.out.println("⚠ Erro ao executar operação de funcionário: " + e.getMessage());
        }
    }

    // ----- MENU PRODUTO -----
    private static void menuProduto(ProdutoDAO produtoDAO) {
        System.out.println("\n--- Produtos ---");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Pesquisar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Deletar");
        System.out.println("5 - Listar todos");
        int opc = lerInt("Escolha: ");

        try {
            switch (opc) {
                case 1 -> {
                    String nome = lerString("Nome: ");
                    String especieStr = lerString("Especie (Alimento, Bebida, Eletronico, Vestimenta, Utensilio): ");
                    Especie especie = Especie.fromString(especieStr);
                    float preco = lerFloat("Preço: ");
                    LocalDate validade = lerData("Validade (AAAA-MM-DD): ");
                    String codFornecedor = lerString("Fornecedor (documento): ");

                    Produto produto = new Produto(LocalDate.now(), validade, especie, nome, preco, codFornecedor);
                    produtoDAO.salvar(produto);
                    System.out.println("✅ Produto cadastrado com sucesso!");
                }
                case 2 -> {
                    String nome = lerString("Nome para pesquisar: ");
                    List<Produto> produtos = produtoDAO.pesquisar(
                            new Produto(LocalDate.now(), LocalDate.now().plusDays(1), Especie.ALIMENTO, nome, 0, ""));
                    if (produtos.isEmpty()) {
                        System.out.println("Nenhum produto encontrado!");
                    } else {
                        System.out.printf("%-30s %-15s %-10s%n", "NOME", "ESPÉCIE", "PREÇO");
                        produtos.forEach(p -> System.out.printf("%-30s %-15s R$%-10.2f%n",
                                p.getNome(), p.getEspecie(), p.getPreco()));
                    }
                }
                case 3 -> {
                    String nome = lerString("Nome do produto: ");
                    float preco = lerFloat("Novo preço: ");
                    Produto p = new Produto(LocalDate.now(), LocalDate.now().plusDays(30), Especie.ALIMENTO, nome, preco, "");
                    produtoDAO.atualizar(p);
                    System.out.println("✅ Produto atualizado!");
                }
                case 4 -> {
                    String nome = lerString("Nome do produto: ");
                    produtoDAO.deletar(new Produto(LocalDate.now(), LocalDate.now().plusDays(1), Especie.ALIMENTO, nome, 0, ""));
                    System.out.println("✅ Produto deletado!");
                }
                case 5 -> {
                    List<Produto> produtos = produtoDAO.listarTodos();
                    if (produtos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado!");
                    } else {
                        System.out.printf("%-30s %-15s %-10s %-20s%n", "NOME", "ESPÉCIE", "PREÇO", "FORNECEDOR");
                        produtos.forEach(p -> System.out.printf("%-30s %-15s R$%-10.2f %-20s%n",
                                p.getNome(), p.getEspecie(), p.getPreco(), p.getCod_fornecedor()));
                    }
                }
                default -> System.out.println("Opção inválida!");
            }
        } catch (RuntimeException e) {
            System.out.println("⚠ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠ Erro inesperado: " + e.getMessage());
        }
    }

}
