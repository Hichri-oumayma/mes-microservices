package com.agriculteur.service.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ImadaDTO {

    @JsonProperty("id")
    private int id;

    @JsonProperty("libelle")
    private String libelle;

    public ImadaDTO() {}

    public ImadaDTO(int id, String libelle) {
        this.id = id;
        this.libelle = libelle;
    }

    public int getId_imada() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
}
