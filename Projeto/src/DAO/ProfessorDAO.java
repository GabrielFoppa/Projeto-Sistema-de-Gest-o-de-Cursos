package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Conexao.Conexao;
import entities.Professor;

public class ProfessorDAO {

	// Método para cadastrar Professor
	public void cadastrarProfessor(Professor professor) {

		String sql = "INSERT INTO professor (nome, dataNascimento, cpf, telefone, grauAcademico, Endereco_idEndereco) VALUES (? ,? ,?, ?, ?, ?)";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setString(1, professor.getNome());
			stmt.setString(2, professor.getDataNascimento());
			stmt.setString(3, professor.getCpf());
			stmt.setString(4, professor.getTelefone());
			stmt.setString(5, professor.getGrauAcademico());
			stmt.setInt(6, professor.getEndereco_idEndereco());

			stmt.executeUpdate();

			System.out.println("Professor Cadastrado!");

		} catch (SQLException e) {
			System.err.println("Erro ao cadastrar Professor: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Método para atualizar Professor
	public void atualizarProfessor(Professor professor) {

		String sql = "UPDATE professor SET nome = ?, dataNascimento = ?, cpf = ?, telefone = ?, grauAcademico = ?, Endereco_idEndereco = ? WHERE idProfessor = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setString(1, professor.getNome());
			stmt.setString(2, professor.getDataNascimento());
			stmt.setString(3, professor.getCpf());
			stmt.setString(4, professor.getTelefone());
			stmt.setString(5, professor.getGrauAcademico());
			stmt.setInt(6, professor.getEndereco_idEndereco());
			stmt.setInt(7, professor.getIdProfessor());

			stmt.executeUpdate();

			System.out.println("Dados do Professor Atualizado!");

		} catch (SQLException e) {
			System.err.println("Erro ao atualizar Professor: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Método para excluir um Professor
	public void excluirProfesor(int idProfessor) {

		String sql = "DELETE FROM professor WHERE idProfessor = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idProfessor);
			stmt.executeUpdate();

		} catch (Exception e) {
			System.err.println("Erro ao excluir Professor: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Método para consultar Professor pelo ID
	public void consultarProfessor(int idProfessor) {

		String sql = "SELECT * FROM professor WHERE idProfessor = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idProfessor);

			try (ResultSet rs = stmt.executeQuery()) {

				if (rs.next()) {

					Professor professor = new Professor();

					professor.setIdProfessor(rs.getInt("idProfessor"));
					professor.setNome(rs.getString("nome"));
					professor.setDataNascimento(rs.getString("dataNascimento"));
					professor.setCpf(rs.getString("cpf"));
					professor.setTelefone(rs.getString("telefone"));
					professor.setGrauAcademico(rs.getString("grauAcademico"));
					professor.setEndereco_idEndereco(rs.getInt("Endereco_idEndereco"));

					professor.exibirInformacoes();

				}

			}

		} catch (SQLException e) {
			System.err.println("Erro ao consultar Professor: " + e.getMessage());
			e.printStackTrace();
		}

	}

	// Método para listar todos os Professores
	public List<Professor> listarTodos() {

		List<Professor> listaProfessores = new ArrayList<>();
		String sql = "SELECT * FROM professor";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {

				Professor professor = new Professor();

				professor.setNome(rs.getString("nome"));
				professor.setDataNascimento(rs.getString("dataNascimento"));
				professor.setCpf(rs.getString("cpf"));
				professor.setTelefone(rs.getString("telefone"));
				professor.setGrauAcademico(rs.getString("grauAcademico"));
				professor.setEndereco_idEndereco(rs.getInt("Endereco_idEndereco"));

				listaProfessores.add(professor);
			}

		} catch (SQLException e) {
			System.err.println("Erro ao listar todos os Professores: " + e.getMessage());
		}

		return listaProfessores;

	}

}
