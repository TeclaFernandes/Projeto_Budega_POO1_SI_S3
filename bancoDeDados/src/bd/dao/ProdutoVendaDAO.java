package bd.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import bd.entities.ProdutoVenda;

public class ProdutoVendaDAO extends AbstractDAO<ProdutoVenda>{

	@Override
	public void salvar(ProdutoVenda produtoVenda) throws SQLException {

		Connection conn = getConnection();
		int cod_vendaSalvar = produtoVenda.getCod_venda();
		int cod_produtoSalvar = produtoVenda.getCod_produto();
		
		String querry = "INSERT INTO produtoVenda (cod_venda, cod_produto) VALUES (" + cod_vendaSalvar + cod_produtoSalvar + ");";
		conn.createStatement().executeQuery(querry);
		
	}

	@Override
	public List<ProdutoVenda> pesquisar(ProdutoVenda t) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void atualizar(ProdutoVenda t) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deletar(ProdutoVenda t) throws SQLException {
		// TODO Auto-generated method stub
		
	}
	
	

}
