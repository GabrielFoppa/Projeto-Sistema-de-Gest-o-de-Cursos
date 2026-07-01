package entities;

import java.util.ArrayList;
import java.util.List;

public class Curso {

	private Integer idCurso;
	private String nomeCurso;
	private double cargaHoraria;
	private Integer Instituicao_idInstituicao; // FK de Instituição

	private List<Aluno> alunos = new ArrayList<>();
	private List<Professor> professores = new ArrayList<>();

	public Curso(String nome, double cargaHoraria, int instituicao) {
		this.nomeCurso = nome;
		this.cargaHoraria = cargaHoraria;
		this.Instituicao_idInstituicao = instituicao;
	}

	public Curso() {
	}

	public Integer getIdCurso() {
		return idCurso;
	}

	public void setIdCurso(Integer idCurso) {
		this.idCurso = idCurso;
	}

	public String getNomeCurso() {
		return nomeCurso;
	}

	public void setNomeCurso(String nomeCurso) {
		this.nomeCurso = nomeCurso;
	}

	public double getCargaHoraria() {
		return cargaHoraria;
	}

	public void setCargaHoraria(float cargaHoraria) {
		this.cargaHoraria = cargaHoraria;
	}

	public Integer getInstituicao_idInstituicao() {
		return Instituicao_idInstituicao;
	}

	public void setInstituicao_idInstituicao(Integer instituicao_idInstituicao) {
		Instituicao_idInstituicao = instituicao_idInstituicao;
	}

	public void setCargaHoraria(double cargaHoraria) {
		this.cargaHoraria = cargaHoraria;
	}

	public List<Aluno> getAlunos() {
		return alunos;
	}

	public void setAlunos(List<Aluno> alunos) {
		this.alunos = alunos;
	}

	public List<Professor> getProfessores() {
		return professores;
	}

	public void setProfessores(List<Professor> professores) {
		this.professores = professores;
	}

	// Método para adicionar aluno no curso
	public void addAluno(Aluno aluno) {

		if (!this.alunos.contains(aluno)) {
			this.alunos.add(aluno);
			System.out.println();
		}
	}

	// Método para remover aluno no curso
	public void removerAluno(Aluno aluno) {
		this.alunos.remove(aluno);
	}

	// Método para adicionar professor no curso
	public void addProfessor(Professor professor) {

		if (!this.professores.contains(professor)) {
			this.professores.add(professor);
		}
	}

	// Método para remover professor no curso
	public void removerProfessor(Professor professor) {
		this.professores.remove(professor);
	}

	// Método para adicionar carga horaria
	public void addCargaHoraria(int cargaHoraria) {

		if (cargaHoraria > 0) {
			this.cargaHoraria += cargaHoraria;
		} else {
			System.out.println("Carga horária inválida");
		}

	}

	// Método para alterar carga horaria
	public void alterarCargaHoraria(int novaCargaHoraria) {

		if (novaCargaHoraria > 0) {
			this.cargaHoraria += novaCargaHoraria;
		} else {
			System.out.println("Nova carga horária inválida");
		}

	}

	// Método para exibir todos os professor existentes no curso
	public void exibirProfesssores() {
		for (Professor p : professores) {
			System.out.println(p);
		}
	}

	// Método para exibir todos os alunos existentes no curso
	public void exibirAlunos() {
		for (Aluno a : alunos) {
			System.out.println(a);
		}
	}

}
