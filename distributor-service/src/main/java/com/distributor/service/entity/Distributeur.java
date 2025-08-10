package com.distributor.service.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "distributeurs")
@Data
public class Distributeur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "iddistributeur") 
    private int idDistributeur;

    private String nomprenom;
    private String telephone;
    private String adresse;
    private String nomcommercial;
    private String matriculefiscal;
    private String autorisation;
    private Boolean etat;
    private String login;
    private String motdepasse;

    @Column(name = "gouvernorats_id_gouvernorat")
    private int gouvernoratId;

    @Column(name = "delegations_iddelegation")
    private int delegationId;

    @Column(name = "imadas_id_imada")
    private int imadaId;

	public int getIdDistributeur() {
		return idDistributeur;
	}

	public void setIdDistributeur(int idDistributeur) {
		this.idDistributeur = idDistributeur;
	}

	public String getNomprenom() {
		return nomprenom;
	}

	public void setNomprenom(String nomprenom) {
		this.nomprenom = nomprenom;
	}

	public String getTelephone() {
		return telephone;
	}

	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	public String getAdresse() {
		return adresse;
	}

	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}

	public String getNomcommercial() {
		return nomcommercial;
	}

	public void setNomcommercial(String nomcommercial) {
		this.nomcommercial = nomcommercial;
	}

	public String getMatriculefiscal() {
		return matriculefiscal;
	}

	public void setMatriculefiscal(String matriculefiscal) {
		this.matriculefiscal = matriculefiscal;
	}

	public String getAutorisation() {
		return autorisation;
	}

	public void setAutorisation(String autorisation) {
		this.autorisation = autorisation;
	}

	public Boolean getEtat() {
		return etat;
	}

	public void setEtat(Boolean etat) {
		this.etat = etat;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getMotdepasse() {
		return motdepasse;
	}

	public void setMotdepasse(String motdepasse) {
		this.motdepasse = motdepasse;
	}

	public int getGouvernoratId() {
		return gouvernoratId;
	}

	public void setGouvernoratId(int gouvernoratId) {
		this.gouvernoratId = gouvernoratId;
	}

	public int getDelegationId() {
		return delegationId;
	}

	public void setDelegationId(int delegationId) {
		this.delegationId = delegationId;
	}

	public int getImadaId() {
		return imadaId;
	}

	public void setImadaId(int imadaId) {
		this.imadaId = imadaId;
	}

}
