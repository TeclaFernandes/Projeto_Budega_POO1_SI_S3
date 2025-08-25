package bd.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bd.entities.Funcionario;
import bd.projeto.config.Connector;

public class FuncionarioDAO extends AbstractDAO<Funcionario>{

	@Override
	public void salvar(Funcionario funcionario) throws SQLException {
		
		String querry = "INSERT INTO funcionario (cpf, nome, funcao, divisao) VALUES (?, ?, ?, ?);";
		try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(querry); ) {
		
		stmt.setString(1, funcionario.getCpf());
		stmt.setString(2, funcionario.getNome());
		stmt.setString(3, funcionario.getFuncao());
		stmt.setString(4, funcionario.getDivisao());
		
		stmt.executeUpdate();
		
		System.out.println("✅ Funcionário cadastrado!");
		}
		
		catch (SQLException e) {
			
        	if (e.getErrorCode() == 1062) {
                System.out.println("Erro: Já existe um registro com o mesmo documento.");
                
            }
        	
        	else System.out.println("Erro ao salvar funcionairo: " + e);
		}
		
	}

	@Override
	public List<Funcionario> pesquisar(Funcionario funcionario) {
	    List<Funcionario> funcionarios = new ArrayList<>();
	    String query = "SELECT * FROM funcionario WHERE cpf = ?";
	    
	    try (Connection conn = getConnection(); 
	         PreparedStatement stmt = conn.prepareStatement(query)) {
	        
	        stmt.setString(1, funcionario.getCpf());
	        var rs = stmt.executeQuery();
	        
	        while (rs.next()) {
	            Funcionario f = new Funcionario(
	                rs.getString("cpf"),
	                rs.getString("nome"),
	                rs.getString("funcao"),
	                rs.getString("divisao")
	            );
	            funcionarios.add(f);
	        }
	    } catch (SQLException e) {
	        System.out.println("Erro ao pesquisar funcionário: " + e);
	    }
	    return funcionarios;
	}

	@Override
	public void atualizar(Funcionario funcionario) {
	    String query = "UPDATE funcionario SET nome = ?, funcao = ?, divisao = ? WHERE cpf = ?";
	    
	    try (Connection conn = getConnection(); 
	         PreparedStatement stmt = conn.prepareStatement(query)) {
	        
	        stmt.setString(1, funcionario.getNome());
	        stmt.setString(2, funcionario.getFuncao());
	        stmt.setString(3, funcionario.getDivisao());
	        stmt.setString(4, funcionario.getCpf());
	        
	        stmt.executeUpdate();
	    } catch (SQLException e) {
	        System.out.println("Erro ao atualizar funcionário: " + e);
	    }
	}

	@Override
	public void deletar(Funcionario funcionario) {
	    String query = "DELETE FROM funcionario WHERE cpf = ?";
	    
	    try (Connection conn = getConnection(); 
	         PreparedStatement stmt = conn.prepareStatement(query)) {
	        
	        stmt.setString(1, funcionario.getCpf());
	        stmt.executeUpdate();
	    } catch (SQLException e) {
	        System.out.println("Erro ao deletar funcionário: " + e);
	    }
	}

	public List<Funcionario> listarTodos() {
	    List<Funcionario> funcionarios = new ArrayList<>();
	    String query = "SELECT * FROM funcionario";

	    try (Connection conn = Connector.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(query);
	         ResultSet rs = stmt.executeQuery()) {

	        while (rs.next()) {
	            funcionarios.add(new Funcionario(
	                rs.getString("cpf"),
	                rs.getString("nome"),
	                rs.getString("funcao"),
	                rs.getString("divisao")
	            ));
	        }

	    } catch (SQLException e) {
	        System.out.println("Erro ao listar funcionários: " + e);
	    }

	    return funcionarios;
	}

}
