package bd.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bd.entities.Especie;
import bd.entities.Produto;
import bd.projeto.config.Connector;

public class ProdutoDAO extends AbstractDAO<Produto> {

    @Override
    public void salvar(Produto produto) {
        String query = "INSERT INTO produto (data_de_entrada, data_de_validade, especie, nome, preco, cod_fornecedor) "
                     + "VALUES (?, ?, ?, ?, ?, ?);";

        try (Connection conn = getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setDate(1, Date.valueOf(produto.getData_de_entrada()));
            stmt.setDate(2, Date.valueOf(produto.getData_de_validade()));
            stmt.setString(3, produto.getEspecie());
            stmt.setString(4, produto.getNome());
            stmt.setFloat(5, produto.getPreco());
            stmt.setNString(6, produto.getCod_fornecedor()); // Corrigido para long

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao salvar produto: " + e);
        }
    }

    @Override
    public List<Produto> pesquisar(Produto produto) {
        List<Produto> produtos = new ArrayList<>();
        String query = "SELECT * FROM produto WHERE especie = ? OR nome LIKE ?";

        try (Connection conn = getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, produto.getEspecie());
            stmt.setString(2, "%" + produto.getNome() + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                produtos.add(new Produto(
                        rs.getDate("data_de_entrada").toLocalDate(),
                        rs.getDate("data_de_validade").toLocalDate(),
                        Especie.fromString(rs.getString("especie")),
                        rs.getString("nome"),
                        rs.getFloat("preco"),
                        rs.getString("cod_fornecedor") // Corrigido para long
                ));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao realizar query produtos: " + e);
        }

        return produtos;
    }

    @Override
    public void atualizar(Produto produto) {
        String query = "UPDATE produto SET data_de_entrada = ?, data_de_validade = ?, especie = ?, nome = ?, preco = ?, cod_fornecedor = ? WHERE nome = ?";

        try (Connection conn = getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setDate(1, Date.valueOf(produto.getData_de_entrada()));
            stmt.setDate(2, Date.valueOf(produto.getData_de_validade()));
            stmt.setString(3, produto.getEspecie());
            stmt.setString(4, produto.getNome());
            stmt.setFloat(5, produto.getPreco());
            stmt.setString(6, produto.getCod_fornecedor());
            stmt.setString(7, produto.getNome());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar produto: " + e);
        }
    }

    @Override
    public void deletar(Produto produto) {
        String query = "DELETE FROM produto WHERE nome = ?";

        try (Connection conn = getConnection(); 
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, produto.getNome());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao apagar linha produto: " + e);
        }
    }

    public List<Produto> listarTodos() {
        List<Produto> produtos = new ArrayList<>();
        String query = "SELECT * FROM produto";

        try (Connection conn = Connector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                produtos.add(new Produto(
                        rs.getDate("data_de_entrada").toLocalDate(),  // Corrigido
                        rs.getDate("data_de_validade").toLocalDate(), // Corrigido
                        Especie.fromString(rs.getString("especie")),
                        rs.getString("nome"),
                        rs.getFloat("preco"),
                        rs.getString("cod_fornecedor")                 // Corrigido
                ));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar produtos: " + e);
        }

        return produtos;
    }
}
