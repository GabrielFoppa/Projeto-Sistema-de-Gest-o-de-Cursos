package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import Conexao.Conexao;
import entities.Responsavel;

public class ResponsavelDAO {

	// Método para cadastrar Responsavel
	public int cadastrarResponsavel(Responsavel responsavel) {

	    String sql = "INSERT INTO responsavel (nome, dataNascimento, cpf, telefone) VALUES (?, ?, ?, ?)";

	    try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(
	            sql,
	            Statement.RETURN_GENERATED_KEYS)) {

	        stmt.setString(1, responsavel.getNome());
	        stmt.setString(2, responsavel.getDataNascimento());
	        stmt.setString(3, responsavel.getCpf());
	        stmt.setString(4, responsavel.getTelefone());

	        int linhas = stmt.executeUpdate();

	        if (linhas > 0) {
	            ResultSet rs = stmt.getGeneratedKeys();

	            if (rs.next()) {
	                return rs.getInt(1);
	            }
	        }

	    } catch (SQLException e) {
	        System.err.println("Erro ao cadastrar Responsável: " + e.getMessage());
	    }

	    return -1;

	}

	// Método para atualizar Responsavel
	public void atualizarResponsavel(Responsavel responsavel) {

		String sql = "UPDATE responsavel SET nome = ?, dataNascimento = ?, cpf = ?, telefone = ?, parentesco = ? WHERE idResponsavel = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setString(1, responsavel.getNome());
			stmt.setString(2, responsavel.getDataNascimento());
			stmt.setString(3, responsavel.getCpf());
			stmt.setString(4, responsavel.getTelefone());

			stmt.executeUpdate();

		} catch (SQLException e) {
			System.err.println("Erro ao atualizar Responsável: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Método para excluir Responsavel
	public void excluirResponsvel(int idResponsavel) {

		String sql = "DELETE FROM responsavel WHERE idResponsavel = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idResponsavel);
			stmt.executeUpdate();

		} catch (SQLException e) {
			System.err.println("Erro ao excluir Responsável: " + e.getMessage());
			e.printStackTrace();
		}

	}

	// Método para consultar Responsavel pelo ID
	public void consultaResponsavel(int idResponsavel) {

		String sql = "SELECT * FROM responsavel WHERE idResponsavel = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idResponsavel);

			try (ResultSet rs = stmt.executeQuery()) {

				if (rs.next()) {

					Responsavel responsavel = new Responsavel();

					responsavel.setNome(rs.getString("nome"));
					responsavel.setDataNascimento(rs.getString("dataNascimento"));
					responsavel.setCpf(rs.getString("cpf"));
					responsavel.setTelefone(rs.getString("telefone"));

				}

			}

		} catch (SQLException e) {
			System.err.println("Erro ao consultar Responsável pelo ID: " + e.getMessage());
			e.printStackTrace();
		}

	}

	// Método para consultar todos os Responsavel
	public List<Responsavel> listarTodos() {

		List<Responsavel> listaResponsavel = new ArrayList<>();
		String sql = "SELECT * FROM responsavel";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {

				Responsavel responsavel = new Responsavel();

				responsavel.setNome(rs.getString("nome"));
				responsavel.setDataNascimento(rs.getString("dataNascimento"));
				responsavel.setCpf(rs.getString("cpf"));
				responsavel.setTelefone(rs.getString("telefone"));

				listaResponsavel.add(responsavel);

			}

		} catch (SQLException e) {
			System.err.println("Erro ao listar todos os Responsáveis: " + e.getMessage());
		}

		return listaResponsavel;
	}

}
