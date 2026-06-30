package bd.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import bd.projeto.config.Connector;

public abstract class AbstractDAO<T> {
	
	protected Connection getConnection() throws SQLException  {
		return Connector.getConnection();
	}
	
	public abstract void salvar(T t) throws SQLException;
	public abstract List<T> pesquisar(T t) throws SQLException;
	public abstract void atualizar(T t) throws SQLException;
	public abstract void deletar(T t) throws SQLException;
}
