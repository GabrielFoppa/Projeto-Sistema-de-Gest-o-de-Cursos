package entities;

import java.util.ArrayList;
import java.util.List;

public class Professor extends Pessoa {

	private Integer idProfessor;
	private Integer Endereco_idEndereco;
	private String grauAcademico;
	private List<Endereco> endereco = new ArrayList<>();
	private List<Curso> curso = new ArrayList<>();

	public Professor(String nome, String dataNascimento, String cpf, String telefone, String grauAcademico,
			int enderecoProfessor) {
		super(nome, dataNascimento, cpf, telefone);
		this.grauAcademico = grauAcademico;
		this.Endereco_idEndereco = enderecoProfessor;
	}

	public Professor() {

	}

	public Integer getIdProfessor() {
		return idProfessor;
	}

	public void setIdProfessor(Integer idProfessor) {
		this.idProfessor = idProfessor;
	}

	public Integer getEndereco_idEndereco() {
		return Endereco_idEndereco;
	}

	public void setEndereco_idEndereco(Integer endereco_idEndereco) {
		Endereco_idEndereco = endereco_idEndereco;
	}

	public String getGrauAcademico() {
		return grauAcademico;
	}

	public void setGrauAcademico(String grauAcademico) {
		this.grauAcademico = grauAcademico;
	}

	public List<Endereco> getEndereco() {
		return endereco;
	}

	public void setEndereco(List<Endereco> endereco) {
		this.endereco = endereco;
	}

	public List<Curso> getCurso() {
		return curso;
	}

	public void setCurso(List<Curso> curso) {
		this.curso = curso;
	}

	@Override
	public void exibirInformacoes() {
		System.out.println("ID: " + getIdProfessor());
		System.out.println("Nome: " + getNome());
		System.out.println("Data Nascimento: " + getDataNascimento());
		System.out.println("CPF: " + getCpf());
		System.out.println("Telefone: " + getTelefone());
		System.out.println("Grau Acadêmico: " + getGrauAcademico());
		System.out.println("FK do Endereço: " + getEndereco_idEndereco());
	}

	// Método para adicionar grau acadêmico
	public void addGrauAcademico(String grauAcademico) {
		this.grauAcademico = grauAcademico;
	}

	// Método para atualizar grau acadêmico
	public void atualizarGrauAcademico(String novoGrauAcademico) {
		this.grauAcademico = novoGrauAcademico;
	}

	// Método para listar cursos vinculados ao professor
	public void listarCursos() {

		if (curso == null) {
			System.out.println("Nenhum curso vinculado");
		} else {
			for (Curso c : curso) {
				System.out.println(c);
			}
		}

	}

	// Método para adicionar nota para um aluno
	public void addNota(Curso curso, Aluno aluno, Notas nota) {

		if (curso.getAlunos().contains(aluno)) {

			aluno.getNota().add(nota);
			System.out.println("Nota adicionada");
		}
	}

	// Método para remover nota para um aluno
	public void removerNota(Curso curso, Aluno aluno, Notas nota) {

		if (curso.getAlunos().contains(aluno)) {

			aluno.getNota().remove(nota);
		}
	}

	// Método para adicionar Endereço do Professor
	public void addEndereco(Endereco endereco) {
		if (!this.endereco.contains(endereco)) {
			this.endereco.add(endereco);
		}
	}

	// Método para remover Endereço do Professor
	public void remover(Endereco endereco) {
		this.endereco.remove(endereco);
	}

}
