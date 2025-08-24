package bd.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bd.entities.Cliente;

public class ClienteDAO extends AbstractDAO<Cliente>{

	@Override
	public void salvar(Cliente cliente) throws SQLException {
		
		Connection conn = getConnection();
		String nomeSalvar = cliente.getNome();
		int documentoSalvar = cliente.getDocumento();
		
		
		String querry = "INSERT INTO cliente (documento, nome) VALUES (" + nomeSalvar + documentoSalvar + ");";
		conn.createStatement().executeQuery(querry);
		
	}

	@Override
	public List<Cliente> pesquisar(Cliente cliente) throws SQLException {
		// TODO Auto-generated method stub
		
		return new ArrayList<Cliente>();
		
	}

	@Override
	public void atualizar(Cliente cliente) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deletar(Cliente cliente) throws SQLException {
		// TODO Auto-generated method stub
		
	}
	
	
}
