package com.localisationservice.entity;


import jakarta.persistence.*;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name = "gouvernorats")
public class Gouvernorat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_gouvernorat")
    private Integer id;

    @Column(nullable = false, length = 45)
    private String libelle;

    @OneToMany(mappedBy = "gouvernorat", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Delegation> delegations;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public List<Delegation> getDelegations() { return delegations; }
    public void setDelegations(List<Delegation> delegations) { this.delegations = delegations; }
}