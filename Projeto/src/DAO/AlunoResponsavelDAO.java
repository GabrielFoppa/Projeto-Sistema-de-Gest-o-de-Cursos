package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Conexao.Conexao;
import entities.AlunoResponsavel;

public class AlunoResponsavelDAO {

	// Método para cadastrar responsavel
	public void cadastrarResponsave(int idAluno, int idResponsavel, String parentesco) {

		String sql = "INSERT INTO Aluno_Responsavel (Aluno_idAluno, Responsavel_idResponsavel, parentesco) VALUES (?, ?, ?)";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idAluno);
			stmt.setInt(2, idResponsavel);
			stmt.setString(3, parentesco);

			stmt.executeUpdate();

			System.out.println("Responsável Vinculado ao Aluno!");

		} catch (SQLException e) {
			System.err.println("Erro ao cadastrar responsável: " + e.getMessage());
		}

	}

	// Método para remover responsavel
	public void deletarAlunoResponsavel(int idAluno, int idResponsavel) {

		String sql = "DELETE FROM Aluno_Responsavel WHERE Aluno_idAluno = ? AND Responsavel_idResponsavel = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idAluno);
			stmt.setInt(2, idResponsavel);

			stmt.executeUpdate();

			System.out.println("Responsável Removido!");

		} catch (SQLException e) {
			System.err.println("Erro ao deletar Responsável: " + e.getMessage());
		}
	}

	// Método para listar todos os responsáveis do aluno
	public List<AlunoResponsavel> lista(int idAluno) {

		List<AlunoResponsavel> listaResponsavel = new ArrayList<>();
		String sql = "select a.nome, r.nomeResponsavel\r\n" + "from aluno a\r\n" + "inner join Aluno_Responsavel ar\r\n"
				+ "on a.idAluno = ar.Aluno_idAluno\r\n" + "inner join responsavel r\r\n"
				+ "on r.idResponsavel = ar.Responsavel_idResponsavel\r\n" + "where a.idAluno = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idAluno);

			try (ResultSet rs = stmt.executeQuery()) {

				while (rs.next()) {

					AlunoResponsavel ac = new AlunoResponsavel();

					ac.setNomeAluno(rs.getString("nome"));
					ac.setNomeResponsavel(rs.getString("nomeResponsavel"));

					listaResponsavel.add(ac);

				}

			}

		} catch (SQLException e) {
			System.err.println("Erro ao Listar Responsáveis!" + e.getMessage());
		}

		return listaResponsavel;
	}

}
