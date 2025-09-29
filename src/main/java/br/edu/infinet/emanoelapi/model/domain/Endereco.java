package br.edu.infinet.emanoelapi.model.domain;

public class Endereco {

	
	// vincular endereços motorista e usuário
	
	private String cep;
	private String localidade;
	
	
	public String getCep() {
		return cep;
	}
	public void setCep(String cep) {
		this.cep = cep;
	}
	public String getLocalidade() {
		return localidade;
	}
	public void setLocalidade(String localidade) {
		this.localidade = localidade;
	}
	
	
}
