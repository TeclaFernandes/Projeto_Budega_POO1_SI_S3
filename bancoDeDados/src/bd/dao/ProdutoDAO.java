package bd.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import bd.entities.Produto;

public class ProdutoDAO extends AbstractDAO<Produto> {

	@Override
	public void salvar(Produto produto) throws SQLException {
		
		Connection conn = getConnection();
		Date dataDeEntradaSQL = Date.valueOf(produto.getData_de_entrada());
		Date dataDeValidadeSQL = Date.valueOf(produto.getData_de_validade());
		String especie = produto.getEspecie();
		String nome = produto.getNome();
		float preco = produto.getPreco();
		
		int codFornecedor = produto.getCod_fornecedor();
		
		String querry = "INSERT INTO produto (data_de_entrada, data_de_validade, especie, nome, preco, cod_fornecedor) "
				+ "VALUES (" + dataDeEntradaSQL + dataDeValidadeSQL + especie + nome + preco + codFornecedor + ");";
		
		conn.createStatement().executeQuery(querry);
		
		
	}

	@Override
	public List<Produto> pesquisar(Produto produto) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void atualizar(Produto produto) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deletar(Produto produto) throws SQLException {
		// TODO Auto-generated method stub
		
	}

}
