package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Conexao.Conexao;
import entities.AlunoCurso;

public class AlunoCursoDAO {

	// Método para adicionar aluno no curso
	public void addVinculoAlunoCurso(int idAluno, int idCurso) {

		String sql = "INSERT INTO Aluno_Curso (Aluno_idAluno, Curso_idCurso) VALUES (?, ?)";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idAluno);
			stmt.setInt(2, idCurso);

			stmt.executeUpdate();

			System.out.println("Aluno Adicionado no Curso!");

		} catch (SQLException e) {
			System.err.println("Erro ao Adicionar Aluno no Curso!");
		}

	}

	// Método para remover Aluno do Curso
	public void removerAlunoDoCurso(int idAluno, int idCurso) {

		String sql = "DELETE FROM Aluno_Curso WHERE Aluno_idAluno = ? AND Curso_idCurso = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idAluno);
			stmt.setInt(2, idCurso);

			stmt.executeUpdate();

			System.out.println("Aluno Removido do Curso!");

		} catch (SQLException e) {
			System.err.println("Erro ao Remover Aluno no Curso!" + e.getMessage());
		}

	}

	// Método para listar os cursos que o aluno faz
	public List<AlunoCurso> listaAluno(int idAluno) {

		List<AlunoCurso> listaAluno = new ArrayList<>();
		String sql = "select a.idAluno ,a.nome, c.idCurso, c.nomeCurso\r\n" + "from aluno a\r\n"
				+ "inner join aluno_curso ac\r\n" + "on a.idAluno = ac.aluno_idAluno\r\n" + "inner join curso c\r\n"
				+ "on c.idCurso = ac.curso_idCurso\r\n" + "where Aluno_idAluno = ?;";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idAluno);

			try (ResultSet rs = stmt.executeQuery()) {

				while (rs.next()) {

					AlunoCurso lista = new AlunoCurso();

					lista.setIdAluno(rs.getInt("idAluno"));
					lista.setNomeAluno(rs.getString("nome"));

					lista.setIdCurso(rs.getInt("idCurso"));
					lista.setNomeCurso(rs.getString("nomeCurso"));

					listaAluno.add(lista);

				}

			}

		} catch (SQLException e) {
			System.err.println("Erro ao Listar Cursos do Aluno!" + e.getMessage());
			e.printStackTrace();
		}

		return listaAluno;
	}

	// Método para listar todos os alunos em um Curso
	public List<AlunoCurso> listaCurso(int idCurso) {

		List<AlunoCurso> listaCurso = new ArrayList<>();
		String sql = "SELECT c.idCurso, c.nomeCurso, a.idAluno, a.nome\r\n" + "FROM curso c\r\n" + "INNER JOIN aluno_curso ac\r\n"
				+ "ON c.idCurso = ac.curso_idCurso\r\n" + "INNER JOIN aluno a\r\n"
				+ "ON a.idAluno = ac.aluno_idAluno\r\n" + "WHERE ac.Curso_idCurso = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idCurso);

			try (ResultSet rs = stmt.executeQuery()) {

				while (rs.next()) {

					AlunoCurso lista = new AlunoCurso();

					lista.setIdCurso(rs.getInt("idCurso"));
					lista.setNomeCurso(rs.getString("nomeCurso"));

					lista.setIdAluno(rs.getInt("idAluno"));
					lista.setNomeAluno(rs.getString("nome"));

					listaCurso.add(lista);

				}

			}

		} catch (SQLException e) {
			System.err.println("Erro ao Listar Alunos no Curso!" + e.getMessage());
			e.printStackTrace();
		}

		return listaCurso;

	}

}
