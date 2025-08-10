package com.alimentation.service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "consommations")
public class Consommation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idconsommation;

    private int quantite; // <-- nombre de كغ ou شكارة

    @Enumerated(EnumType.STRING)
    private UniteConsommation unite; // <-- نوع الوحدة : كغ أو شكارة

    @ManyToOne
    @JoinColumn(name = "aliments_id_aliments")
    private Aliment aliment;

    @ManyToOne
    @JoinColumn(name = "animaux_idanimal")
    private Animal animal;

    public Consommation() {}

    public Consommation(int quantite, UniteConsommation unite, Aliment aliment, Animal animal) {
        this.quantite = quantite;
        this.unite = unite;
        this.aliment = aliment;
        this.animal = animal;
    }

    public int getIdconsommation() {
        return idconsommation;
    }

    public void setIdconsommation(int idconsommation) {
        this.idconsommation = idconsommation;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public UniteConsommation getUnite() {
        return unite;
    }

    public void setUnite(UniteConsommation unite) {
        this.unite = unite;
    }

    public Aliment getAliment() {
        return aliment;
    }

    public void setAliment(Aliment aliment) {
        this.aliment = aliment;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }
}
