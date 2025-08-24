package bd.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import bd.entities.Fornecedor;

public class FornecedorDAO extends AbstractDAO<Fornecedor>{

	@Override
	public void salvar(Fornecedor fornecedor) throws SQLException {

		Connection conn = getConnection();
		String documentoSalvar = fornecedor.getDocumento();
		String nomeSalvar = fornecedor.getNome();
		String divisaoSalvar = fornecedor.getDivisao();
		
		String querry = "INSERT INTO fornecedor (documento, nome, divisao) VALUES (" + documentoSalvar + nomeSalvar + divisaoSalvar + ");";
		conn.createStatement().executeQuery(querry);
		
	}

	@Override
	public List<Fornecedor> pesquisar(Fornecedor t) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void atualizar(Fornecedor t) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deletar(Fornecedor t) throws SQLException {
		// TODO Auto-generated method stub
		
	}
	
	
	
}
