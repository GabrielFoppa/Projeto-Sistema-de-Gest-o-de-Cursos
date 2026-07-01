package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Conexao.Conexao;
import entities.Instituicao;

public class InstituicaoDAO {

	// Método para cadastrar Instituicao
	public void cadastrarInstituicao(Instituicao instituicao) {

		String sql = "INSERT INTO Instituicao (nome, Endereco_idEndereco) VALUES (?, ?)";

		PreparedStatement ps;

		try {
			ps = Conexao.getConexao().prepareStatement(sql);

			ps.setString(1, instituicao.getNome());
			ps.setInt(2, instituicao.getEndereco_idEndereco());

			ps.executeUpdate();

			System.out.println("Instituição Cadastrada!");

		} catch (SQLException e) {
			System.err.println("Erro ao inserir os dados da Instituição: " + e.getLocalizedMessage());
			e.printStackTrace();
		}

	}

	// Método para excluir Instituição pelo nome
	public void excluirInstituicao(String nome) {

		String sql = "DELETE FROM instituicao WHERE nome = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setString(1, nome);
			stmt.executeUpdate();

		} catch (SQLException e) {
			System.err.println("Erro ao deletar a Instituição pelo nome: " + e.getMessage());
		}

	}

	// Método para atualizar Instituição pelo nome
	public void atualizarInstituicao(Instituicao instituicao) {

		String sql = "UPDATE instituicao SET nome = ?, Endereco_idEndereco = ? WHERE idInstituicao = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setString(1, instituicao.getNome());
			stmt.setInt(2, instituicao.getEndereco_idEndereco());
			stmt.setInt(3, instituicao.getIdInstituicao());

			stmt.executeUpdate();
			
			System.out.println("Instituição Atualizada");

			

		} catch (SQLException e) {
			System.err.println("Erro ao atualizar dados da Instituição: " + e.getMessage());
			e.printStackTrace();
		}

	}

	// Método para consultar Instituição pelo seu ID
	public Instituicao consultaInstituicaoID(int idInstituicao) {

		String sql = "SELECT * FROM instituicao WHERE idInstituicao = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idInstituicao);

			try (ResultSet rs = stmt.executeQuery()) {

				if(rs.next()) {
					
					Instituicao ins = new Instituicao();

					ins.setIdInstituicao(rs.getInt("idInstituicao"));
					ins.setNome(rs.getString("nome"));
					ins.setEndereco_idEndereco(rs.getInt("Endereco_idEndereco"));
					
					return ins;
				}

			}
			
		} catch (SQLException e) {
			System.err.println("Erro ao consultar pelo ID: " + e.getMessage());
		}
		return null;

	}

	// Método para listar todas as Instituições
	public List<Instituicao> listarTodos() {

		List<Instituicao> listaInst = new ArrayList<>();
		String sql = "SELECT * FROM instituicao";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {

				Instituicao inst = new Instituicao();

				inst.setIdInstituicao(rs.getInt("idInstituicao"));
				inst.setNome(rs.getString("nome"));
				inst.setEndereco_idEndereco(rs.getInt("Endereco_idEndereco"));

				listaInst.add(inst);

			}

		} catch (SQLException e) {
			System.err.println("Erro ao listar todas as Instituições:" + e.getMessage());
		}

		return listaInst;

	}

}
