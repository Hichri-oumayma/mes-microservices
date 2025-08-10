package com.statistique_service.dto;

import lombok.Data;
import java.util.List;

@Data
public class CreateLigneStatistiqueRequest {
    private int nombre;
    private int animalId;
    private List<CreateLigneLigneStatistiqueRequest> sousLignes;
	public int getNombre() {
		return nombre;
	}
	public void setNombre(int nombre) {
		this.nombre = nombre;
	}
	public int getAnimalId() {
		return animalId;
	}
	public void setAnimalId(int animalId) {
		this.animalId = animalId;
	}
	public List<CreateLigneLigneStatistiqueRequest> getSousLignes() {
		return sousLignes;
	}
	public void setSousLignes(List<CreateLigneLigneStatistiqueRequest> sousLignes) {
		this.sousLignes = sousLignes;
	}
}