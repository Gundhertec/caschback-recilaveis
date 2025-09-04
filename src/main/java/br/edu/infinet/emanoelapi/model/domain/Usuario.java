package br.edu.infinet.emanoelapi.model.domain;

public class Usuario extends Pessoa{
	//public String nome;
	private int cpf; 
	private double cash; 
	private Boolean ativo; 
	
	@Override
	public String toString() {
		return String.format("o usuario %s, pertencente ao cpf %d "
				+ "tem R$ %.2f de cashback, e esta %s.  ",
				super.toString(), cpf, cash, ativo ? "ativo" : "inativo" );
	}

	@Override
	public String ObterTipo() {
		// TODO Auto-generated method stub
		return ("Usuário");
	}
	
}
