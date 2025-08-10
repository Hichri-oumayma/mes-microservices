package com.localisationservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
@Table(name = "imadas")
public class Imada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_imada")
    private Integer id;

    @Column(nullable = false,length = 45)
    private String libelle;

    @ManyToOne
    @JoinColumn(name = "delegations_iddelegation", nullable = false)
    private Delegation delegation;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public Delegation getDelegation() { return delegation; }
    public void setDelegation(Delegation delegation) { this.delegation = delegation; }
}