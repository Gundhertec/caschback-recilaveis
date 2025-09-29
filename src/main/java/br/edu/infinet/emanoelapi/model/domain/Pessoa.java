package br.edu.infinet.emanoelapi.model.domain;

public abstract class Pessoa {
	
	
	private String nome;
	private String email;
	private Integer cpf;
	private String telefone;
	
	
	//criação do construtor
	
	
	@Override
	public String toString() {
		return String.format("%s - %s - %s - %s",nome, email, cpf, telefone);
		
	}
	
	public String ObterTipo() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Integer getCpf() {
		return cpf;
	}

	public void setCpf(Integer cpf) {
		this.cpf = cpf;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}


	

	
		
	
	


}
