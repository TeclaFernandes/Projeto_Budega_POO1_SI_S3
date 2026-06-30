package bd.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import bd.entities.Venda;

public class VendaDAO extends AbstractDAO<Venda> {

	@Override
	public void salvar(Venda venda) throws SQLException {
		Connection conn = getConnection();
		
		int codCliente = venda.getCod_cliente();
		int codFuncionario = venda.getCod_funcionario();
		
		String querry = "INSERT INTO venda(cod_cliente, cod_funcionario) VALUES"
				+ codCliente + codFuncionario + ");";
		
		conn.createStatement().executeQuery(querry);
		
	}

	@Override
	public List<Venda> pesquisar(Venda venda) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void atualizar(Venda venda) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deletar(Venda venda) throws SQLException {
		// TODO Auto-generated method stub
		
	}

}
