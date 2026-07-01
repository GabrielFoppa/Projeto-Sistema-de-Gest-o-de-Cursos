package entities;

import java.util.ArrayList;
import java.util.List;

public class Instituicao {

	private Integer idInstituicao;
	private Integer Endereco_idEndereco; // FK de Endereco
	private String nome;
	private List<Endereco> endereco = new ArrayList<>();
	private List<Curso> curso = new ArrayList<>();

	public Instituicao(String nome, Integer endereco_idEndereco) {
		this.nome = nome;
		Endereco_idEndereco = endereco_idEndereco;
	}

	public Instituicao() {

	}

	public Integer getIdInstituicao() {
		return idInstituicao;
	}

	public void setIdInstituicao(Integer idInstituicao) {
		this.idInstituicao = idInstituicao;
	}

	public Integer getEndereco_idEndereco() {
		return Endereco_idEndereco;
	}

	public void setEndereco_idEndereco(Integer endereco_idEndereco) {
		Endereco_idEndereco = endereco_idEndereco;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<Endereco> getEndereco() {
		return endereco;
	}

	public List<Curso> getCurso() {
		return curso;
	}

	public Instituicao instituiocaoExiste(List<Instituicao> instituicoes, String nomeInstituicao) {
		for (Instituicao i : instituicoes) {
			if (i.getNome().equals(nomeInstituicao)) {
				return i;
			}
		}

		throw new RuntimeException("Instituição não encontrada!");
	}

	// Método para adicionar curso na instituição
	public void addCurso(Curso curso) {
		if (!this.curso.contains(curso)) {
			this.curso.add(curso);
			System.out.println("Curso adicionado");
		}
	}

	// Método para alterar o nome do curso
	public void alterarNomeCurso(Curso curso, String nomeNovoCurso) {

		curso.setNomeCurso(nomeNovoCurso);
		System.out.println("Nome do curso alterado com sucesso");

	}

	// Método para remover curso na instituição
	public void removerCurso(Curso curso) {
		this.curso.remove(curso);
	}

	// Método para adicionar endereço na instituição
	public void addEndereco(Endereco endereco) {
		if (!this.endereco.contains(endereco)) {
			this.endereco.add(endereco);
			System.out.println("Endereço adicionado");
		}
	}

	// Método para remover endereço na instituição
	public void removerEndereco(Endereco endereco) {
		this.endereco.remove(endereco);
	}

	// Método para listar os cursos da Instituição
	public void listarCursos() {

		System.out.println("Curso da Instituição");

		for (Curso c : curso) {
			System.out.println(c);
		}
	}

}
