package bd.projeto;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import bd.projeto.config.Connector;

public class Main {

	public static void main(String[] args) {
		
		
		/* Exemplo de uso */
		try {
			Connection con = Connector.getConnection();
			ResultSet result = con.createStatement().executeQuery("SHOW DATABASES;");
			
			while (result.next()) {
				
				System.out.println(result.getString("database"));
			}

		}
		
		catch (SQLException e) {
			System.out.print(e);
		}
		
		
	}

}
