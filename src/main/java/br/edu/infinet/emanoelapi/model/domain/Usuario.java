


package br.edu.infinet.emanoelapi.model.domain;

public class Usuario extends Pessoa{
	//public String nome;
	private int inscricao; 
	private double cash; 
	private boolean ativo; 
	
	
	@Override
	public String toString() {
		return String.format("o usuario %s, pertencente ao cpf %d "
				+ "tem R$ %.2f de cashback, e esta %s.  ",
				super.toString(), super.getCpf(), cash, ativo ? "ativo" : "inativo" );
	}

	@Override
	public String ObterTipo() {
		// TODO Auto-generated method stub
		return "usuário";
	}
	
	
	
	public int getInscricao() {
		return inscricao;
	}

	public void setInscricao(int inscricao) {
		this.inscricao = inscricao;
	}

	public double getCash() {
		return cash;
	}

	public void setCash(double cash) {
		this.cash = cash;
	}

	public boolean isAtivo() {
		return ativo;
	}

	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}


}
