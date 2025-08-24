package bd.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bd.entities.Cliente;

public class ClienteDAO extends AbstractDAO<Cliente>{

	@Override
	public void salvar(Cliente cliente) throws SQLException {
		
		Connection conn = getConnection();
			
		String querry = "INSERT INTO cliente (documento, nome) VALUES (?, ?);";
		PreparedStatement stmt = conn.prepareStatement(querry);
		
		stmt.setString(1, cliente.getDocumento());
		stmt.setString(2, cliente.getNome());
		
		stmt.executeUpdate();
		
	}

	@Override
	public List<Cliente> pesquisar(Cliente cliente) throws SQLException {
		
		Cliente c = null;
		List<Cliente> clientes = new ArrayList<Cliente>();
		Connection conn = getConnection();		
		
		PreparedStatement stmt = conn.prepareStatement("SELECT * FROM cliente WHERE documento LIKE ?");
		
		stmt.setString(1, cliente.getDocumento());
		ResultSet rs = stmt.executeQuery();
		
		if (rs.next()) {
			c = new Cliente(rs.getString("documento"), rs.getString("nome"));
			clientes.add(c);
		}
		
		/* Passa tudo para uma lista, para acessar, basta colocar clientes[0] */
		return clientes;
		
	}

	@Override
	public void atualizar(Cliente cliente) throws SQLException {
		
		Connection conn = getConnection();
		
		String querry = "UPDATE cliente SET nome = ? WHERE documento LIKE ?";
		
		PreparedStatement stmt = conn.prepareStatement(querry);
		stmt.setString(1, cliente.getNome());
		stmt.setString(2, cliente.getDocumento());
		
		stmt.executeUpdate();
		
		
	}

	@Override
	public void deletar(Cliente cliente) throws SQLException {


		Connection conn = getConnection();
		
		String querry = "DELETE FROM cliente WHERE documento = ?";
		
		PreparedStatement stmt = conn.prepareStatement(querry);
		
		stmt.setString(1, cliente.getDocumento());
		
		
		
	}
	
	
}
