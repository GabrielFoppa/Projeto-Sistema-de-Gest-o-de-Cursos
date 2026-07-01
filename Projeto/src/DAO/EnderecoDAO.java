package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Conexao.Conexao;
import entities.Endereco;

public class EnderecoDAO {

	// Método para cadastrar Endereco
	public void cadastrarEndereco(Endereco endereco) {

		String sql = "INSERT INTO endereco (cep, uf, cidade, bairro, rua, numero, complemento) VALUES (?, ?, ?, ?, ?, ?, ?)";

		PreparedStatement stmt;

		try {

			stmt = Conexao.getConexao().prepareStatement(sql);

			stmt.setString(1, endereco.getCep());
			stmt.setString(2, endereco.getUf());
			stmt.setString(3, endereco.getCidade());
			stmt.setString(4, endereco.getBairro());
			stmt.setString(5, endereco.getRua());
			stmt.setInt(6, endereco.getNumero());
			stmt.setString(7, endereco.getComplemento());

			stmt.executeUpdate();
			stmt.close();

			System.out.println("Endereço Cadastrado!");

		} catch (SQLException e) {
			System.err.println("Erro ao inserir os dados do Endereço");
		}

	}

	// Método para atualizar Endereço pelo ID
	public void atualizarEndereco(Endereco endereco) {

		String sql = "UPDATE endereco SET cep = ?, uf = ?, cidade = ?, bairro = ?, rua = ?, numero = ?, complemento = ? WHERE idEndereco = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setString(1, endereco.getCep());
			stmt.setString(2, endereco.getUf());
			stmt.setString(3, endereco.getCidade());
			stmt.setString(4, endereco.getBairro());
			stmt.setString(5, endereco.getRua());
			stmt.setInt(6, endereco.getNumero());
			stmt.setString(7, endereco.getComplemento());
			stmt.setInt(8, endereco.getIdEndereco());

			stmt.executeUpdate();

			System.out.println("Endereço Atualizado!");

		} catch (SQLException e) {
			System.err.println("Erro ao atualizar dados do Endereço: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Método para excluir Endereço
	public void excluirEndereco(int idEndereco) {

		String sql = "DELETE FROM endereco WHERE idEndereco = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idEndereco);
			stmt.executeUpdate();

			System.out.println("Endereço Removido!");

		} catch (SQLException e) {
			System.err.println("Erro ao excluir dados do Endereço: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Método para listar Endereço pelo ID
	public void listarEndereco(int idEndereco) {

		String sql = "SELECT * FROM endereco WHERE idEndereco = ?";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql)) {

			stmt.setInt(1, idEndereco);

			try (ResultSet rs = stmt.executeQuery()) {

				if (rs.next()) {

					Endereco endereco = new Endereco();

					endereco.setIdEndereco(rs.getInt("idEndereco"));
					endereco.setCep(rs.getString("cep"));
					endereco.setUf(rs.getString("uf"));
					endereco.setCidade(rs.getString("cidade"));
					endereco.setBairro(rs.getString("bairro"));
					endereco.setRua(rs.getString("rua"));
					endereco.setNumero(rs.getInt("numero"));
					endereco.setComplemento(rs.getString("complemento"));
					
					endereco.exibirEndereco();

				}

			}

		} catch (SQLException e) {
			System.err.println("Erro ao consultar Endereco pelo ID: " + e.getMessage());
			e.printStackTrace();
		}

	}

	// Método para todos listar Endereço
	public List<Endereco> listarTodos() {

		List<Endereco> listaEndereco = new ArrayList<Endereco>();
		String sql = "SELECT * FROM endereco";

		try (PreparedStatement stmt = Conexao.getConexao().prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {

				Endereco endereco = new Endereco();

				endereco.setIdEndereco(rs.getInt("idEndereco"));
				endereco.setCep(rs.getString("cep"));
				endereco.setUf(rs.getString("uf"));
				endereco.setCidade(rs.getString("cidade"));
				endereco.setBairro(rs.getString("bairro"));
				endereco.setRua(rs.getString("rua"));
				endereco.setNumero(rs.getInt("numero"));
				endereco.setComplemento(rs.getString("complemento"));

				listaEndereco.add(endereco);

				endereco.exibirEndereco();

			}

		} catch (SQLException e) {
			System.err.println("Erro ao consultar todos os Endereco: " + e.getMessage());
			e.printStackTrace();
		}

		return listaEndereco;

	}

}
