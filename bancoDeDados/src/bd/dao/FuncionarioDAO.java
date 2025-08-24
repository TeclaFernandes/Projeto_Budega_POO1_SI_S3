package bd.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import bd.entities.Funcionario;

public class FuncionarioDAO extends AbstractDAO<Funcionario>{

	@Override
	public void salvar(Funcionario funcionario) throws SQLException {
		
		Connection conn = getConnection();
		String cpfSalvar = funcionario.getCpf();
		String nomeSalvar = funcionario.getNome();
		String funcaoSalvar = funcionario.getFuncao();
		String divisaoSalvar = funcionario.getDivisao();
		
		String querry = "INSERT INTO funcionario (cpf, nome, funcao, divisao) VALUES (" + cpfSalvar + nomeSalvar + funcaoSalvar + divisaoSalvar + ");";
		conn.createStatement().executeQuery(querry);
		
	}

	@Override
	public List<Funcionario> pesquisar(Funcionario t) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void atualizar(Funcionario t) throws SQLException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deletar(Funcionario t) throws SQLException {
		// TODO Auto-generated method stub
		
	}
	
	

}
