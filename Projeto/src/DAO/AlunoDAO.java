package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import Conexao.Conexao;
import entities.Aluno;
import entities.Curso;

public class AlunoDAO {

	// Método para cadastrar Aluno
	public int cadastrarAluno(Aluno aluno) {

		String sql = "INSERT INTO aluno (nome, dataNascimento, cpf, telefone, numeroMatricula, Endereco_idEndereco) VALUES (? ,? ,?, ?, ?, ?)";

		try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			ps.setString(1, aluno.getNome());
			ps.setString(2, aluno.getDataNascimento());
			ps.setString(3, aluno.getCpf());
			ps.setString(4, aluno.getTelefone());
			ps.setInt(5, aluno.getNumeroMatricula());
			ps.setInt(6, aluno.getEndereco_idEndereco());

			ps.executeUpdate();

			System.out.println("Aluno Cadastrada!");

			ResultSet rs = ps.getGeneratedKeys();

			if (rs.next()) {
				return rs.getInt(1);
			}

		} catch (SQLException e) {
			System.err.println("Erro ao inserir os dados do Aluno: " + e.getMessage());
		}

		return -1;

	}

	// Método para atualizar Aluno pelo ID
	public void atualizarAluno(Aluno aluno) {

		String sql = "UPDATE aluno SET nome = ?, dataNascimento = ?, cpf = ?, telefone = ? WHERE idAluno = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setString(1, aluno.getNome());
			stmt.setString(2, aluno.getDataNascimento());
			stmt.setString(3, aluno.getCpf());
			stmt.setString(4, aluno.getTelefone());
			stmt.setInt(5, aluno.getIdAluno());

			stmt.executeUpdate();

			System.out.println("Dados do Aluno Atualizados!");

		} catch (SQLException e) {
			System.err.println("Erro ao atualizar dados da Aluno: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Método para alterar o endereco do Aluno
	public void alterarEndereco(Aluno aluno) {

		String sql = "UPDATE aluno SET Endereco_idEndereco = ? WHERE idAluno = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, aluno.getEndereco_idEndereco());
			stmt.setInt(2, aluno.getIdAluno());

			stmt.executeUpdate();

			System.out.println("Endereco Aluno Atualizado!");

		} catch (SQLException e) {
			System.err.println("Erro ao atualizar endereço do Aluno: " + e.getMessage());
			e.printStackTrace();
		}

	}

	// Método para excluir Aluno pelo ID
	public void excluirAluno(int numeroMatricula) {

		String sql = "DELETE FROM aluno WHERE numeroMatricula = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, numeroMatricula);
			stmt.executeUpdate();

		} catch (SQLException e) {
			System.err.println("Erro ao deletar Aluno: " + e.getMessage());
			e.printStackTrace();
		}

	}

	// Método para remover Endereço
	public void removerEndereco(Aluno aluno) {

		String sql = "UPDATE aluno SET Endereco_idEndereco = NULL WHERE idAluno = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, aluno.getIdAluno());

			stmt.executeUpdate();

			System.out.println("Endereco Aluno Removido!");

		} catch (SQLException e) {
			System.err.println("Erro ao remover endereço do Aluno: " + e.getMessage());
			e.printStackTrace();
		}

	}

	// Método para consultar Aluno pelo ID
	public void consultarAluno(int idAluno) {

		String sql = "SELECT * FROM aluno WHERE idAluno = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idAluno);

			try (ResultSet rs = stmt.executeQuery()) {

				if (rs.next()) {

					Aluno aluno = new Aluno();

					aluno.setIdAluno(rs.getInt("idAluno"));
					aluno.setNome(rs.getString("nome"));
					aluno.setDataNascimento(rs.getString("dataNascimento"));
					aluno.setCpf(rs.getString("cpf"));
					aluno.setTelefone(rs.getString("telefone"));
					aluno.setNumeroMatricula(rs.getInt("numeroMatricula"));
					aluno.setEndereco_idEndereco(rs.getInt("Endereco_idEndereco"));

					aluno.exibirInformacoes();

				}

			}

		} catch (SQLException e) {
			System.err.println("Erro ao consultar Aluno pelo ID: " + e.getMessage());
			e.printStackTrace();
		}

	}

	// Método para listar todos os Alunos
	public List<Aluno> listarTodos() {

		List<Aluno> listaAluno = new ArrayList<Aluno>();
		String sql = "SELECT * FROM aluno";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {
				Aluno aluno = new Aluno();

				aluno.setIdAluno(rs.getInt("idAluno"));
				aluno.setNome(rs.getString("nome"));
				aluno.setDataNascimento(rs.getString("dataNascimento"));
				aluno.setCpf(rs.getString("cpf"));
				aluno.setTelefone(rs.getString("telefone"));
				aluno.setNumeroMatricula(rs.getInt("numeroMatricula"));
				aluno.setEndereco_idEndereco(rs.getInt("Endereco_idEndereco"));
				aluno.setCurso_idCurso(rs.getInt("Curso_idCurso"));

				listaAluno.add(aluno);

			}

		} catch (SQLException e) {
			System.err.println("Erro ao listar todos os Alunos:" + e.getMessage());
		}

		return listaAluno;

	}

	public List<Aluno> listarAlunosCurso() {

		List<Aluno> listaAlunoCurso = new ArrayList<Aluno>();
		String sql = "SELECT a.nome, a.numeroMatricula, c.nomeCurso FROM aluno a INNER JOIN curso c ON a.Curso_idCurso = c.idCurso";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {

				Aluno aluno = new Aluno();

				aluno.setNome(rs.getString("nome"));
				aluno.setNumeroMatricula(rs.getInt("numeroMatricula"));

				Curso curso = new Curso();
				curso.setNomeCurso(rs.getString("nomeCurso"));

				aluno.getCurso().add(curso);

				listaAlunoCurso.add(aluno);
			}

		} catch (SQLException e) {
			System.err.println("Erro ao listar todos os Alunos do Curso:" + e.getMessage());
		}

		return listaAlunoCurso;

	}

}
