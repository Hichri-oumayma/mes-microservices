package com.statistique_service.dto;

import lombok.Data;

@Data
public class AnimalDTO {
    private Integer id;
    private String nom;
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
    
    
}