package com.alimentation.service.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "aliments")
public class Aliment {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id_aliments")
    private Integer idAliment;

    private String nom;

    @OneToMany(mappedBy = "aliment", cascade = CascadeType.ALL)
    private List<Consommation> consommations;

    public Aliment() {}

    public Aliment(String nom) {
        this.nom = nom;
    }


    public Integer getIdAliment() {
		return idAliment;
	}

	public void setIdAliment(Integer idAliment) {
		this.idAliment = idAliment;
	}

	public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Consommation> getConsommations() {
        return consommations;
    }

    public void setConsommations(List<Consommation> consommations) {
        this.consommations = consommations;
    }
}