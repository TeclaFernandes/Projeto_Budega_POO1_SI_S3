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

public class ProdutoDAO extends AbstractDAO<Produto> {

	@Override
	public void salvar(Produto produto) {
		
		
		String querry = "INSERT INTO produto (data_de_entrada, data_de_validade, especie, nome, preco, cod_fornecedor) "
				+ "VALUES (?, ?, ?, ?, ?, ?);";
		
		try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(querry);){
			
			Date dataDeEntradaSQL = Date.valueOf(produto.getData_de_entrada());
			Date dataDeValidadeSQL = Date.valueOf(produto.getData_de_validade());
			
			stmt.setDate(1, dataDeEntradaSQL);
			stmt.setDate(2, dataDeValidadeSQL);
			stmt.setString(3, produto.getEspecie());
			stmt.setString(4, produto.getNome());
			stmt.setFloat(5,  produto.getPreco());
			
			stmt.setInt(6, produto.getCod_fornecedor());
			
			stmt.executeUpdate();
		}
		
		catch (SQLException e) {
			
			System.out.println("Erro ao salvar produto: " + e);
		}
		
	}

	@Override
	public List<Produto> pesquisar(Produto produto) {
		Produto p = null;
		
		try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement("SELECT * FROM produto WHERE especie = ? OR nome LIKE ?");) {
			
			List<Produto> produtos = new ArrayList<Produto>();
			
			stmt.setString(1, produto.getEspecie());
			stmt.setString(2, "%" + produto.getNome() + "%");
			
			ResultSet rs = stmt.executeQuery();
			
			while (rs.next()) {
				
				LocalDate de = rs.getDate("data_de_entrada").toLocalDate();
				LocalDate dv = rs.getDate("data_de_validade").toLocalDate();
				Especie es = Especie.fromString(rs.getString("especie"));
				
				p = new Produto(de, dv, es, rs.getString("nome"), rs.getFloat("preco"), rs.getInt("cod_fornecedor"));
				
				produtos.add(p);
				}
			
			return produtos;
		}
		
		catch (SQLException e ) {
			System.out.println("Erro ao realizar query produtos: " + e);
			return null;
		}
	}

	@Override
	public void atualizar(Produto produto) {
		
		String querry = "UPDATE produto SET data_de_entrada = ?, data_de_validade = ?, especie = ?, nome = ?, preco = ? WHERE nome = ?";
		
		try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(querry);)
		
			{
			
			stmt.setDate(1, Date.valueOf(produto.getData_de_entrada()));
			stmt.setDate(2, Date.valueOf(produto.getData_de_validade()));
			stmt.setString(3, produto.getEspecie());
			stmt.setString(4, produto.getNome());
			stmt.setDouble(5, produto.getPreco());
			stmt.setString(6, produto.getNome());
			
			stmt.executeUpdate();
			}
			
		catch (SQLException e) {
			System.out.println("Erro ao atualizar produto: " + e);
		}
		
	}

	@Override
	public void deletar(Produto produto) {
		
		String querry = "DELETE FROM produto WHERE nome = ?";
		
		try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(querry);) {
			
			stmt.setString(1, produto.getNome());
			stmt.executeUpdate();
		}
		
		catch (SQLException e ) {
			
			System.out.println("Erro ao apagar linha produto: " + e);
			
		}
	}

}
