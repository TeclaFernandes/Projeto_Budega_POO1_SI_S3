package bd.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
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

	@Override
	public List<ProdutoVenda> pesquisar(ProdutoVenda prodVenda) throws SQLException {
		
		String querry =  "SELECT * FROM produto_venda WHERE (cod_produto = ? OR cod_venda = ?);";
		ProdutoVenda pv;
		List<ProdutoVenda> listapv = new ArrayList<ProdutoVenda>();
		
		try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(querry)) {
			
			stmt.setInt(1, prodVenda.getCod_produto());
			stmt.setInt(2, prodVenda.getCod_venda());
			
			ResultSet rs = stmt.executeQuery();
			
			while (rs.next()) {
				pv = new ProdutoVenda(rs.getInt("cod_venda"), rs.getInt("cod_produto"));
				listapv.add(pv);
			}
			
		}
		
		catch (SQLException e) {
			
			System.out.println("Erro ao buscar produtos venda" + e);
			return null;
		} 
	
		return null;
	}

	@Override
	public void atualizar(ProdutoVenda t) throws SQLException {
		// TODO inserir metodo atualizar
		
	}

	@Override
	public void deletar(ProdutoVenda prodVenda) throws SQLException {
		
		String querry = "DELETE FROM produto_venta WHERE (cod_produto = ? AND cod_venda = ?)";
		try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(querry)) {
			
			stmt.setInt(1, prodVenda.getCod_produto());
			stmt.setInt(2, prodVenda.getCod_venda());
			
			stmt.executeUpdate();
			
		}
		
		catch (SQLException e) {
			
			System.out.println("Erro ao buscar produtos venda" + e);
		} 
	}
	
	

}
