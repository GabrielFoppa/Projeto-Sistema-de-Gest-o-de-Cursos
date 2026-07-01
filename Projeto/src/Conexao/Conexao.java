package Conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

	private static final String url = "jdbc:mysql://localhost:3306/instituicaotestefinal";
	private static final String usuario = "root";
	private static final String senha = "";

	private static Connection conn;

	public static Connection getConexao() {

		try {
			if (conn == null) {
				conn = DriverManager.getConnection(url, usuario, senha);
			}
			return conn;

		} catch (SQLException e) {
			System.out.println("Erro ao conectar ao Banco de Dados: " + e.getMessage());
			e.printStackTrace();
			return null;
		}

	}

}
