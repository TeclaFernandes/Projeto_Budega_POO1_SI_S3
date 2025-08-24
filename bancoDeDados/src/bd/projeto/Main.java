package bd.projeto;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import bd.projeto.config.Connector;

public class Main {
    public static void main(String[] args) throws SQLException {
        try (Scanner sc = new Scanner(System.in)) {
			System.out.println("1 - Testar conexão\n2 - Rodar menu");
			int opcao = sc.nextInt();

			if (opcao == 1) {
			    testarConexao();
			} else if (opcao == 2) {
			    Menu.main(args);
			}
		}
    }

    private static void testarConexao() {
        try (Connection con = Connector.getConnection()) {
            ResultSet result = con.createStatement().executeQuery("SHOW TABLES;");
            while (result.next()) {
                System.out.println(result.getString("Tables_in_budega"));
            }
        } catch (SQLException e) {
            System.out.print(e);
        }
    }
}
