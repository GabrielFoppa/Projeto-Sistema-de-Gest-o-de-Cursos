package entities;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Pessoa {

	private Integer idAluno;
	private Integer Endereco_idEndereco; // FK de Endereco
	private Integer Curso_idCurso; // FK de Curso

	private int numeroMatricula;

	private List<Endereco> endereco = new ArrayList<>();
	private List<Responsavel> responsaveis = new ArrayList<>();
	private List<Notas> nota = new ArrayList<>();
	private List<Curso> curso = new ArrayList<>();

	public Aluno(String nome, String data, String cpf, String telefone, int numeroMatricula, int enderecoAluno) {
		super(nome, data, cpf, telefone);
		this.numeroMatricula = numeroMatricula;
		Endereco_idEndereco = enderecoAluno;
	}

	public Aluno(String nome, String dataNascimento, String cpf, String telefone, Integer idAluno) {
		super(nome, dataNascimento, cpf, telefone);
		this.idAluno = idAluno;
	}

	public Aluno(Integer curso_idCurso, Integer idAluno) {
		Curso_idCurso = curso_idCurso;
		this.idAluno = idAluno;

	}

	public Aluno() {

	}

	public Integer getIdAluno() {
		return idAluno;
	}

	public void setIdAluno(Integer idAluno) {
		this.idAluno = idAluno;
	}

	public Integer getEndereco_idEndereco() {
		return Endereco_idEndereco;
	}

	public void setEndereco_idEndereco(Integer endereco_idEndereco) {
		Endereco_idEndereco = endereco_idEndereco;
	}

	public Integer getCurso_idCurso() {
		return Curso_idCurso;
	}

	public void setCurso_idCurso(Integer curso_idCurso) {
		Curso_idCurso = curso_idCurso;
	}

	public int getNumeroMatricula() {
		return numeroMatricula;
	}

	public void setNumeroMatricula(int numeroMatricula) {
		this.numeroMatricula = numeroMatricula;
	}

	public List<Endereco> getEndereco() {
		return endereco;
	}

	public void setEndereco(List<Endereco> endereco) {
		this.endereco = endereco;
	}

	public List<Responsavel> getResponsaveis() {
		return responsaveis;
	}

	public void setResponsaveis(List<Responsavel> responsaveis) {
		this.responsaveis = responsaveis;
	}

	public List<Notas> getNota() {
		return nota;
	}

	public void setNota(List<Notas> nota) {
		this.nota = nota;
	}

	public List<Curso> getCurso() {
		return curso;
	}

	public void setCurso(List<Curso> curso) {
		this.curso = curso;
	}

	@Override
	public void exibirInformacoes() {
		System.out.println("Aluno: " + getNome());
		System.out.println("Data Nascimento: " + getDataNascimento());
		System.out.println("CPF: " + getCpf());
		System.out.println("Telefone: " + getTelefone());
		System.out.println("Número Matrícula: " + getNumeroMatricula());
		System.out.println("FK do Endereço: " + getEndereco_idEndereco());

	}

	// Método para listar as notas do aluno
	public void listarNotas() {

		System.out.println("Notas no aluno " + getNome());

		if (nota == null) {
			System.out.println("Não existem notas");
		} else {
			for (Notas n : nota) {
				System.out.println(n);
			}
		}

	}

	// Método para calcular a nota final do aluno
	public double calcularNotaFinal() {

		double soma = 0;

		for (Notas n : nota) {
			soma += n.getNotas();
		}

		return soma / nota.size();
	}

	// Método para adicionar Endereço do Aluno
	public void addEndereco(Endereco endereco) {
		if (!this.endereco.contains(endereco)) {
			this.endereco.add(endereco);
		}
	}

	// Método para remover Endereço do Aluno
	public void remover(Endereco endereco) {
		this.endereco.remove(endereco);
	}

	// Método para adicionar responsável
	public void addParentesco(Responsavel NomeResponsaveis) {
		this.responsaveis.add(NomeResponsaveis);
	}

	// Método para remover responsável
	public void removerParentesco(Responsavel NomeResponsaveis) {
		this.responsaveis.remove(NomeResponsaveis);
	}

}
