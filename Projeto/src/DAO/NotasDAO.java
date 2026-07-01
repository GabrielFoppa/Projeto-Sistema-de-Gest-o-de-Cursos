package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Conexao.Conexao;
import entities.Notas;

public class NotasDAO {

	// Método para cadastrar Notas
	public void cadastrarNota(Notas nota) {

		String sql = "INSERT INTO notas (Aluno_idAluno, Professor_idProfessor, Curso_idCurso, notas) VALUES (?, ?, ?, ?)";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, nota.getAluno_idAluno());
			stmt.setInt(2, nota.getProfessor_idProfessor());
			stmt.setInt(3, nota.getCurso_idCurso());
			stmt.setDouble(4, nota.getNotas());

			stmt.executeUpdate();

			System.out.println("Nota Adicionada!");

		} catch (SQLException e) {
			System.err.println("Erro ao cadastrar nota do Aluno: " + e.getMessage());
		}

	}

	// Método para atualizar Notas
	public void atualizarNota(Notas nota) {

		String sql = "UPDATE notas SET notas = ? WHERE idNotas = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setDouble(1, nota.getNotas());
			stmt.setInt(2, nota.getIdNotas());

			stmt.executeUpdate();

			System.out.println("Nota Atualizada!");

		} catch (SQLException e) {
			System.err.println("Erro ao atualizar nota do Aluno: " + e.getMessage());
		}
	}

	// Método para excluir Nota
	public void excluirNota(int idNota) {

		String sql = "DELETE FROM notas WHERE idNotas = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idNota);
			stmt.executeUpdate();

			System.out.println("Nota Removida!");

		} catch (SQLException e) {
			System.err.println("Erro ao excluir nota do Aluno: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Método para calcular média final
	public double mediaFinal(int idAluno, int idCurso) {

		String sql = "SELECT AVG(notas) as \"Média\" FROM notas WHERE Aluno_idAluno = ? AND Curso_idCurso = ?";
		double media = 0.0;

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idAluno);
			stmt.setInt(2, idCurso);

			try (ResultSet rs = stmt.executeQuery()) {

				if (rs.next()) {

					media = rs.getDouble("Média");

				}

			}

		} catch (SQLException e) {
			System.err.println("Erro ao calcular média final do aluno: " + e.getMessage());
		}

		return media;
	}

	// Método para listar todas as Notas de um Aluno
	public List<Notas> listarTodos(int idAluno) {

		String sql = "SELECT * FROM notas WHERE Aluno_idAluno = ?";
		List<Notas> listaNotas = new ArrayList<>();

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idAluno);

			try (ResultSet rs = stmt.executeQuery()) {

				while (rs.next()) {

					Notas nota = new Notas();

					nota.setAluno_idAluno(rs.getInt("Aluno_idAluno"));
					nota.setProfessor_idProfessor(rs.getInt("Professor_idProfessor"));
					nota.setCurso_idCurso(rs.getInt("Curso_idCurso"));
					nota.setNotas(rs.getDouble("notas"));

					listaNotas.add(nota);

					System.out.println("ID Aluno: " + nota.getAluno_idAluno());
					System.out.println("ID do Curso: " + nota.getCurso_idCurso());
					System.out.println("Nota: " + nota.getNotas());

					System.out.println("--------------------------------");

				}
			}

		} catch (SQLException e) {
			System.err.println("Erro ao listar todas as notas do Aluno: " + e.getMessage());
			e.printStackTrace();
		}

		return listaNotas;
	}
}
