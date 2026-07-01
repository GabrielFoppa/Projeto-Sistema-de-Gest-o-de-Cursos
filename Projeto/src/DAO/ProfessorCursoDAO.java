package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Conexao.Conexao;
import entities.ProfessorCurso;

public class ProfessorCursoDAO {

	// Método para adicionar vincular Professor e Curso
	public void vincularProfessorCurso(int idProfessor, int idCurso) {

		String sql = "INSERT INTO Professor_Curso (Professor_idProfessor, Curso_idCurso ) VALUES (?, ?)";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idProfessor);
			stmt.setInt(2, idCurso);

			stmt.executeUpdate();

			System.out.println("Professor Vinculado ao Curso!");

		} catch (SQLException e) {
			System.err.println("Erro ao Vincular Professor ao Curso!");
			e.printStackTrace();
		}

	}

	// Método para remover vinculo Professor e Curso
	public void removerVinculoProfessorCurso(int idProfessor, int idCurso) {

		String sql = "DELETE FROM Professor_Curso WHERE Professor_idProfessor = ? AND Curso_idCurso = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idProfessor);
			stmt.setInt(2, idCurso);

			stmt.executeUpdate();

			System.out.println("Professor Removido do Curso!");

		} catch (SQLException e) {
			System.err.println("Erro ao Remover Vinculo Professor Curso!");
			e.printStackTrace();
		}
	}

	// Método para listar todos os vinculos Professor e Curso
	public List<ProfessorCurso> listarTudo(int idProfessor) {

		List<ProfessorCurso> listarVinculo = new ArrayList<>();

		String sql = "SELECT p.idProfessor, p.nome, c.idCurso, c.nomeCurso " + "FROM Professor p "
				+ "INNER JOIN Professor_Curso pc " + "ON p.idProfessor = pc.Professor_idProfessor "
				+ "INNER JOIN Curso c " + "ON c.idCurso = pc.Curso_idCurso " + "WHERE pc.Professor_idProfessor = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idProfessor);

			try (ResultSet rs = stmt.executeQuery()) {

				while (rs.next()) {

					ProfessorCurso lista = new ProfessorCurso();

					lista.setIdProfessor(rs.getInt("idProfessor"));
					lista.setNomeProfessor(rs.getString("nome"));

					lista.setIdCurso(rs.getInt("idCurso"));
					lista.setNomeCurso(rs.getString("nomeCurso"));

					listarVinculo.add(lista);

				}

			}

		} catch (SQLException e) {
			System.err.println("Erro ao Listar Vinculo Professor Curso!");
			e.printStackTrace();
		}

		return listarVinculo;
	}
	
	// Método para listar apenas os professores que fazem parte do Curso"
	public List<ProfessorCurso> listarProfessoresCurso(int idCurso) {

	    List<ProfessorCurso> lista = new ArrayList<>();

	    String sql = "SELECT c.idCurso, c.nomeCurso, "
	               + "p.idProfessor, p.nome "
	               + "FROM Curso c "
	               + "INNER JOIN Professor_Curso pc "
	               + "ON c.idCurso = pc.Curso_idCurso "
	               + "INNER JOIN Professor p "
	               + "ON p.idProfessor = pc.Professor_idProfessor "
	               + "WHERE c.idCurso = ?";

	    try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

	        stmt.setInt(1, idCurso);

	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {

	            ProfessorCurso pc = new ProfessorCurso();

	            pc.setIdCurso(rs.getInt("idCurso"));
	            pc.setNomeCurso(rs.getString("nomeCurso"));

	            pc.setIdProfessor(rs.getInt("idProfessor"));
	            pc.setNomeProfessor(rs.getString("nome"));

	            lista.add(pc);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return lista;
	}

}
