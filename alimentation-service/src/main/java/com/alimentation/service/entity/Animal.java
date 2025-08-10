package com.alimentation.service.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "animaux")
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idanimal;

    private String nom;

    @OneToMany(mappedBy = "animal", cascade = CascadeType.ALL)
    private List<Consommation> consommations;

    public Animal() {}

    public Animal(String nom) {
        this.nom = nom;
    }

    public int getIdanimal() {
        return idanimal;
    }

    public void setIdanimal(int idanimal) {
        this.idanimal = idanimal;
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