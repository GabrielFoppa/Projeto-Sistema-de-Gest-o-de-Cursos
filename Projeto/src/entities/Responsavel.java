package entities;

public class Responsavel extends Pessoa {

	private Integer idResponsavel;

	public Responsavel(String nome, String dataNascimento, String cpf, String telefone){
		super(nome, dataNascimento, cpf, telefone);
	}

	public Responsavel() {

	}

	public Integer getIdResponsavel() {
		return idResponsavel;
	}

	public void setIdResponsavel(Integer idResponsavel) {
		this.idResponsavel = idResponsavel;
	}


	@Override
	public void exibirInformacoes() {
		System.out.println("Nome do responsável :" + getNome());
	}

}
