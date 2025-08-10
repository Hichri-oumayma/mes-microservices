package com.statistique_service.dto;

import lombok.Data;
import java.util.List;

@Data
public class LigneStatistiqueDTO {
    private Integer idLigneStat;
    private Integer nombre;
    private AnimalDTO animal;  // objet animal (pas juste son id)
    private List<LigneLigneStatistiqueDTO> sousLignes;

    // Constructeur par défaut
    public LigneStatistiqueDTO() {}

    // Constructeur complet
    public LigneStatistiqueDTO(Integer idLigneStat, Integer nombre, AnimalDTO animal, List<LigneLigneStatistiqueDTO> sousLignes) {
        this.idLigneStat = idLigneStat;
        this.nombre = nombre;
        this.animal = animal;
        this.sousLignes = sousLignes;
    }

	public Integer getIdLigneStat() {
		return idLigneStat;
	}

	public void setIdLigneStat(Integer idLigneStat) {
		this.idLigneStat = idLigneStat;
	}

	public Integer getNombre() {
		return nombre;
	}

	public void setNombre(Integer nombre) {
		this.nombre = nombre;
	}

	public AnimalDTO getAnimal() {
		return animal;
	}

	public void setAnimal(AnimalDTO animal) {
		this.animal = animal;
	}

	public List<LigneLigneStatistiqueDTO> getSousLignes() {
		return sousLignes;
	}

	public void setSousLignes(List<LigneLigneStatistiqueDTO> sousLignes) {
		this.sousLignes = sousLignes;
	}

}
