package entities;

public abstract class Pessoa {

	protected String nome;
	protected String dataNascimento;
	protected String cpf;
	protected String telefone;

	public Pessoa(String nome, String dataNascimento, String cpf, String telefone) {
		this.nome = nome;
		this.dataNascimento = dataNascimento;
		this.cpf = cpf;
		this.telefone = telefone;
	}

	public Pessoa() {
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(String dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	// Método para exibir as informações
	public abstract void exibirInformacoes();

	// Método para adicionar nome
	public void addNome(String nome) {
		this.nome = nome;
	}

	// Método para alterar nome
	public void alterarNome(String nomeNovo) {
		this.nome = nomeNovo;
	}

	// Método para adicionar telefone
	public void addTelefone(String telefone) {
		this.telefone = telefone;
	}

	// Método para alterar telefone
	public void alterarTelefone(String telefone) {
		this.telefone = telefone;
	}

	// Método para adicionar dataNascimento
	public void addDataNascimento(String novaDataNascimento) {
		this.dataNascimento = novaDataNascimento;
	}

	// Método para adicionar CPF
	public void addCpf(String cpf) {
		this.cpf = cpf;
	}

}
