package bd.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bd.entities.Cliente;
import bd.projeto.config.Connector;

public class ClienteDAO extends AbstractDAO<Cliente> {

    @Override
    public void salvar(Cliente cliente) {
        String querry = "INSERT INTO cliente (documento, nome) VALUES (?, ?);";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(querry)) {

            stmt.setString(1, cliente.getDocumento());
            stmt.setString(2, cliente.getNome());
            stmt.executeUpdate();
            System.out.println("✅ Cliente cadastrado!");
            
        } catch (SQLException e) {
        	if (e.getErrorCode() == 1062) {
                System.out.println("Erro: Já existe um registro com o mesmo documento.");
                
            }
        	
        	else System.out.println("Erro ao salvar cliente: " + e);
        }
    }

    @Override
    public List<Cliente> pesquisar(Cliente cliente) {
        List<Cliente> clientes = new ArrayList<>();
        String querry = "SELECT * FROM cliente WHERE documento = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(querry)) {

            stmt.setString(1, cliente.getDocumento());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Cliente c = new Cliente(rs.getString("documento"), rs.getString("nome"));
                    clientes.add(c);
                }
            }

        } catch (SQLException e) {
    
            System.out.println("Erro ao pesquisar cliente: " + e);
        	return null;
        	
        }

        return clientes;
    }

    @Override
    public void atualizar(Cliente cliente) {
        String querry = "UPDATE cliente SET nome = ? WHERE documento = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(querry)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getDocumento());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar cliente: " + e);
        }
    }

    @Override
    public void deletar(Cliente cliente) {
        String querry = "DELETE FROM cliente WHERE documento = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(querry)) {

            stmt.setString(1, cliente.getDocumento());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao deletar cliente: " + e);
        }
    }

 // Exemplo para ClienteDAO
    public List<Cliente> listarTodos() {
        List<Cliente> clientes = new ArrayList<>();
        String query = "SELECT * FROM cliente";

        try (Connection conn = Connector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                clientes.add(new Cliente(rs.getString("documento"), rs.getString("nome")));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar clientes: " + e);
        }

        return clientes;
    }

}
