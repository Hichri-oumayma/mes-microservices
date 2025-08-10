package com.agriculteur.service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import lombok.Data;
import jakarta.persistence.*;

@Entity
@Table(name = "agriculteurs")
@Data
public class Agriculteur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;
    private String telephone;
    private String cin;
    private String codeABarre;
    private String adresse;
    private String positionMaps;

    private Integer gouvernoratsIdGouvernorat;
    private Integer delegationsIddelegation;
    private Integer imadasIdImada;
    private Integer distributeurId;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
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
	public Integer getGouvernoratsIdGouvernorat() {
		return gouvernoratsIdGouvernorat;
	}
	public void setGouvernoratsIdGouvernorat(Integer gouvernoratsIdGouvernorat) {
		this.gouvernoratsIdGouvernorat = gouvernoratsIdGouvernorat;
	}
	public Integer getIdDelegation() {
		return delegationsIddelegation;
	}
	public void setDelegationsIddelegation(Integer delegationsIddelegation) {
		this.delegationsIddelegation = delegationsIddelegation;
	}
	public Integer getId_imada() {
		return imadasIdImada;
	}
	public void setImadasIdImada(Integer imadasIdImada) {
		this.imadasIdImada = imadasIdImada;
	}
	public Integer getDistributeurId() {
		return distributeurId;
	}
	public void setDistributeurId(Integer distributeurId) {
		this.distributeurId = distributeurId;
	}
    

}
