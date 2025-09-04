package br.edu.infinet.emanoelapi.model.domain;

public class Motorista extends Pessoa{
	
	private Integer cpf; 
	private double cash; 
	private Boolean ativo;
	
	
	private String statusmotorista;

	@Override
	public String ObterTipo() {
		// TODO Auto-generated method stub
		return ("motorista");
	}

	public String getStatusmotorista() {
		return statusmotorista;
	}

	public void setStatusmotorista(String statusmotorista) {
		this.statusmotorista = statusmotorista;
	}
	
	
	public Integer getCpf() {
		return cpf;
	}

	public void setCpf(Integer cpf) {
		this.cpf = cpf;
	}

	public double getCash() {
		return cash;
	}

	public void setCash(double cash) {
		this.cash = cash;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

}
