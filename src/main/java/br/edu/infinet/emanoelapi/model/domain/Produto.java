package br.edu.infinet.emanoelapi.model.domain;

public class Produto {
	private double kgaluminio;
	private double kgferro;
	private double kgcobre;
	private double kgarrafapet;

	Produto = new produto(Produto);
	
	@Override
	public String toString() {
		
		return("%2f,%2f,%2f,%2f","Kg aluminio","Kg ferro","Kg cobre", "Kg garrafa pet" );
	}
	
	
	public Double getKgaluminio() {
		return kgaluminio;
	}
	public void setKgaluminio(Double kgaluminio) {
		this.kgaluminio = kgaluminio;
	}
	public Double getKgferro() {
		return kgferro;
	}
	public void setKgferro(Double kgferro) {
		this.kgferro = kgferro;
	}
	public Double getKgcobre() {
		return kgcobre;
	}
	public void setKgcobre(Double kgcobre) {
		this.kgcobre = kgcobre;
	}
	public Double getKgarrafapet() {
		return kgarrafapet;
	}
	public void setKgarrafapet(Double kgarrafapet) {
		this.kgarrafapet = kgarrafapet;
	}

}
