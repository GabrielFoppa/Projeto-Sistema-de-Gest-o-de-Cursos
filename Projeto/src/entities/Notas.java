package entities;

public class Notas {

	private Integer idNotas;
	private Integer Aluno_idAluno;
	private Integer Professor_idProfessor;
	private Integer Curso_idCurso;
	private double notas;

	public Notas(Integer aluno_idAluno, Integer professor_idProfessor, Integer curso_idCurso, double nota) {
		Aluno_idAluno = aluno_idAluno;
		Professor_idProfessor = professor_idProfessor;
		Curso_idCurso = curso_idCurso;
		this.notas = nota;
	}

	public Notas(double notas, Integer idNotas) {
		this.notas = notas;
		this.idNotas = idNotas;
	}

	public Notas() {

	}

	public Integer getIdNotas() {
		return idNotas;
	}

	public void setIdNotas(Integer idNotas) {
		this.idNotas = idNotas;
	}

	public Integer getAluno_idAluno() {
		return Aluno_idAluno;
	}

	public void setAluno_idAluno(Integer aluno_idAluno) {
		Aluno_idAluno = aluno_idAluno;
	}

	public Integer getProfessor_idProfessor() {
		return Professor_idProfessor;
	}

	public void setProfessor_idProfessor(Integer professor_idProfessor) {
		Professor_idProfessor = professor_idProfessor;
	}

	public Integer getCurso_idCurso() {
		return Curso_idCurso;
	}

	public void setCurso_idCurso(Integer curso_idCurso) {
		Curso_idCurso = curso_idCurso;
	}

	public double getNotas() {
		return notas;
	}

	public void setNotas(double notas) {
		this.notas = notas;
	}

}
