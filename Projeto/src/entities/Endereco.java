package entities;

public class Endereco {

	private Integer idEndereco; // PK
	private String cep;
	private String uf;
	private String cidade;
	private String bairro;
	private String rua;
	private int numero;
	private String complemento;

	public Endereco(String cep, String uf, String cidade, String bairro, String rua, int numero, String complemento) {
		this.cep = cep;
		this.uf = uf;
		this.cidade = cidade;
		this.bairro = bairro;
		this.rua = rua;
		this.numero = numero;
		this.complemento = complemento;
	}

	public Endereco() {

	}

	public Integer getIdEndereco() {
		return idEndereco;
	}

	public void setIdEndereco(Integer idEndereco) {
		this.idEndereco = idEndereco;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getRua() {
		return rua;
	}

	public void setRua(String rua) {
		this.rua = rua;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	public void exibirEndereco() {
		System.out.println("ID: " + getIdEndereco());
		System.out.println("Cep: " + getCep());
		System.out.println("UF: " + getUf());
		System.out.println("Cidade: " + getCidade());
		System.out.println("Bairro: " + getBairro());
		System.out.println("Rua: " + getRua());
		System.out.println("Número: " + getNumero());
		System.out.println("Complemento: " + getComplemento());
	}

}
