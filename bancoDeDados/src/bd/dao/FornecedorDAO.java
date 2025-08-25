package bd.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bd.entities.Fornecedor;
import bd.projeto.config.Connector;

public class FornecedorDAO extends AbstractDAO<Fornecedor> {

    @Override
    public void salvar(Fornecedor fornecedor) {
        String query = "INSERT INTO fornecedor (documento, nome, divisao) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, fornecedor.getDocumento());
            stmt.setString(2, fornecedor.getNome());
            stmt.setString(3, fornecedor.getDivisao());

            stmt.executeUpdate();
            System.out.println("✅ Fornecedor cadastrado!");

        } catch (SQLException e) {
        	
        	if (e.getErrorCode() == 1062) {
                System.out.println("Erro: Já existe um registro com o mesmo documento.");
                
            }
        	else System.out.println("Erro ao salvar fornecedor: " + e);
        }
    }

    @Override
    public List<Fornecedor> pesquisar(Fornecedor fornecedor) {
        List<Fornecedor> fornecedores = new ArrayList<>();
        String query = "SELECT * FROM fornecedor WHERE nome LIKE ? OR documento = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, "%" + fornecedor.getNome() + "%");
            stmt.setString(2, fornecedor.getDocumento());

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Fornecedor f = new Fornecedor(
                        rs.getString("documento"),
                        rs.getString("nome"),
                        rs.getString("divisao")
                );
                fornecedores.add(f);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao pesquisar fornecedores: " + e);
        }

        return fornecedores;
    }

    @Override
    public void atualizar(Fornecedor fornecedor) {
        String query = "UPDATE fornecedor SET nome = ?, divisao = ? WHERE documento = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, fornecedor.getNome());
            stmt.setString(2, fornecedor.getDivisao());
            stmt.setString(3, fornecedor.getDocumento());

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar fornecedor: " + e);
        }
    }

    @Override
    public void deletar(Fornecedor fornecedor) {
        String query = "DELETE FROM fornecedor WHERE documento = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, fornecedor.getDocumento());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao deletar fornecedor: " + e);
        }
    }

    public List<Fornecedor> listarTodos() {
        List<Fornecedor> fornecedores = new ArrayList<>();
        String query = "SELECT * FROM fornecedor";

        try (Connection conn = Connector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                fornecedores.add(new Fornecedor(
                    rs.getString("documento"),
                    rs.getString("nome"),
                    rs.getString("divisao")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar fornecedores: " + e);
        }

        return fornecedores;
    }

}
