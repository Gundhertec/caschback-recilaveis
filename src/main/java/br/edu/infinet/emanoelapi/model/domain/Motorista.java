package br.edu.infinet.emanoelapi.model.domain;

public class Motorista extends Pessoa{
	

	private double cash; 
	private Boolean ativo;
	private String statusmotorista;

	
	
	@Override
	public String ObterTipo() {
		
		return ("motorista");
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

	public String getStatusmotorista() {
		return statusmotorista;
	}

	public void setStatusmotorista(String statusmotorista) {
		this.statusmotorista = statusmotorista;
	}


	

}
