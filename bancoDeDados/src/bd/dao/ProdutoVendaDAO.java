package bd.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import bd.entities.ProdutoVenda;

public class ProdutoVendaDAO extends AbstractDAO<ProdutoVenda>{
	
	@Override
	public void salvar(ProdutoVenda produtoVenda) throws SQLException {
		
		String querry = "INSERT INTO produtoVenda (cod_venda, cod_produto) VALUES (?, ?);";
		try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(querry);) {

			stmt.setInt(1, produtoVenda.getCod_venda());
			stmt.setInt(2, produtoVenda.getCod_produto());
			stmt.executeQuery();
		}
		
		catch (SQLException e) {
			
			System.out.println("Erro ao salvar produtoVenda: " + e);
			
		}
	}

	
	/* OBS.: 
	 * 
	 * Em vez de retornar a tabela, botei para dar um join entre produtos e vendas
	 * 
	 * */
	@Override
	public List<ProdutoVenda> pesquisar(ProdutoVenda t) throws SQLException {
		
		// TODO: Fazer querry
		String querry = "";
		try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(querry)) {
			
			
		}
	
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
