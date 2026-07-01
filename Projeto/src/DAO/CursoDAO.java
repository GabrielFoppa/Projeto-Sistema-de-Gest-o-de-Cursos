package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Conexao.Conexao;
import entities.Curso;

public class CursoDAO {

	// Método para cadastrar Curso
	public void cadastrarCurso(Curso curso) {

		String sql = "INSERT INTO curso (nomeCurso, cargaHoraria, Instituicao_idInstituicao) VALUES(?, ?, ?)";

		try {
			PreparedStatement ps = Conexao.getConexao().prepareStatement(sql);

			ps.setString(1, curso.getNomeCurso());
			ps.setDouble(2, curso.getCargaHoraria());
			ps.setInt(3, curso.getInstituicao_idInstituicao());

			ps.executeUpdate();

			System.out.println("Curso Cadastrado!");

		} catch (SQLException e) {
			System.err.println("Erro ao adicionar Curso na Instituição: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Método para atualizar Curso
	public void atualizarCurso(Curso curso) {

		String sql = "UPDATE curso SET nomeCurso = ?, cargaHoraria = ?, Instituicao_idInstituicao = ? WHERE idCurso = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setString(1, curso.getNomeCurso());
			stmt.setDouble(2, curso.getCargaHoraria());
			stmt.setInt(3, curso.getInstituicao_idInstituicao());
			stmt.setInt(4, curso.getIdCurso());

			stmt.executeUpdate();
			
			System.out.println("Curso Atualizado");

		} catch (SQLException e) {
			System.err.println("Erro ao atualizar Curso: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Método para excluir um Curso
	public void excluirCurso(int idCurso) {

		String sql = "DELETE FROM curso WHERE idCurso = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idCurso);
			stmt.executeUpdate();

		} catch (SQLException e) {
			System.err.println("Erro ao excluir Curso: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Método para consultar Curso pelo ID
	public void consultarCurso(int idCurso) {

		String sql = "SELECT * FROM curso WHERE idCurso = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idCurso);

			try (ResultSet rs = stmt.executeQuery()) {

				if (rs.next()) {
					Curso curso = new Curso();

					curso.setIdCurso(rs.getInt("idCurso"));
					curso.setNomeCurso(rs.getString("nomeCurso"));
					curso.setCargaHoraria(rs.getFloat("cargaHoraria"));
					curso.setInstituicao_idInstituicao(rs.getInt("Instituicao_idInstituicao"));
				}

			}

		} catch (SQLException e) {
			System.err.println("Erro ao consultar Curso pelo ID: " + e.getMessage());
			e.printStackTrace();
		}

	}

	// Método para listar todos os Cursos
	public List<Curso> listarTodos() {

		List<Curso> listaCurso = new ArrayList<>();
		String sql = "SELECT * FROM curso";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {

				Curso curso = new Curso();

				curso.setIdCurso(rs.getInt("idCurso"));
				curso.setNomeCurso(rs.getString("nomeCurso"));
				curso.setCargaHoraria(rs.getFloat("cargaHoraria"));
				curso.setInstituicao_idInstituicao(rs.getInt("Instituicao_idInstituicao"));

				listaCurso.add(curso);
				
			}

		} catch (SQLException e) {
			System.err.println("Erro ao listar todos os Cursos:" + e.getMessage());
		}

		return listaCurso;
	}

}
