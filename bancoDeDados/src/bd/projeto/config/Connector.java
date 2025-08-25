package bd.projeto.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;



/* Um pouco diferente od material, mas ainda é simples
 * 
 * Basta chamar con = Connector.getConnection() que ele realiza a conexao;
 * Apos isso, stmt = con.createStatement("ComandoSQL") para criar comando SQL
 * Depois, stmt.executeQuery() para executar querry
 * 
 * 
 * */

/* OBS.: Banco ja deve estar criado para funcionar.
 * Executar schema.sql e inserts.sql no server mysql antes
 * */
public class Connector {
	
	private static final String url = "jdbc:mysql://localhost/budega";		// Substituir pela URL do seu banco
	private static final String user = "root";						// Usuario root
	private static final String psswrd = "64207";						// Caso o banco tenha uma senha
	
	/* Metodo para criar conexao (retorna um obj DriverManager que contem a conexao) */
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url, user, psswrd);
		
		
		
	}
	
	
}
