package com.agriculteur.service.DTO;

public class AgriculteurRequest {
    private String nom;
    private String telephone;
    private String cin;
    private String codeABarre;
    private String adresse;
    private String positionMaps;
    private Integer gouvernoratId;
    private Integer delegationId;
    private Integer imadaId;
    private Integer distributeurId;
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public String getCin() {
		return cin;
	}
	public void setCin(String cin) {
		this.cin = cin;
	}
	public String getCodeABarre() {
		return codeABarre;
	}
	public void setCodeABarre(String codeABarre) {
		this.codeABarre = codeABarre;
	}
	public String getAdresse() {
		return adresse;
	}
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	public String getPositionMaps() {
		return positionMaps;
	}
	public void setPositionMaps(String positionMaps) {
		this.positionMaps = positionMaps;
	}
	public Integer getGouvernoratId() {
		return gouvernoratId;
	}
	public void setGouvernoratId(Integer gouvernoratId) {
		this.gouvernoratId = gouvernoratId;
	}
	public Integer getDelegationId() {
		return delegationId;
	}
	public void setDelegationId(Integer delegationId) {
		this.delegationId = delegationId;
	}
	public Integer getImadaId() {
		return imadaId;
	}
	public void setImadaId(Integer imadaId) {
		this.imadaId = imadaId;
	}
	public Integer getDistributeurId() {
		return distributeurId;
	}
	public void setDistributeurId(Integer distributeurId) {
		this.distributeurId = distributeurId;
	}
	
    
    
    
}
