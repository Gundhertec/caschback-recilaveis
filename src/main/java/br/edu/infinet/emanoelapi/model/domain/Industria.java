package br.edu.infinet.emanoelapi.model.domain;

public class Industria {
 private Integer cnpj;
 private String endereco;
 
 
 
 public Integer getCnpj() {
	return cnpj;
}
public void setCnpj(Integer cnpj) {
	this.cnpj = cnpj;
}
public String getEndereco() {
	return endereco;
}
public void setEndereco(String endereco) {
	this.endereco = endereco;
}
public String getTelefone() {
	return telefone;
}
public void setTelefone(String telefone) {
	this.telefone = telefone;
}
private String telefone;
}
