package com.agriculteur.service.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DelegationDTO {

    @JsonProperty("id")
    private int id;

    @JsonProperty("libelle")
    private String libelle;

    public DelegationDTO() {}

    public DelegationDTO(int id, String libelle) {
        this.id = id;
        this.libelle = libelle;
    }

    public int getIdDelegation() {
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
