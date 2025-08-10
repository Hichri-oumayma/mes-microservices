package com.localisationservice.entity;

import jakarta.persistence.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name = "delegations")
public class Delegation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "iddelegation")
    private Integer id;

    @Column(nullable = false, length = 45)
    private String libelle;

    @ManyToOne
    @JoinColumn(name = "gouvernorats_id_gouvernorat", nullable = false)
    private Gouvernorat gouvernorat;

    @OneToMany(mappedBy = "delegation", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Imada> imadas;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public Gouvernorat getGouvernorat() { return gouvernorat; }
    public void setGouvernorat(Gouvernorat gouvernorat) { this.gouvernorat = gouvernorat; }

    public List<Imada> getImadas() { return imadas; }
    public void setImadas(List<Imada> imadas) { this.imadas = imadas; }
}