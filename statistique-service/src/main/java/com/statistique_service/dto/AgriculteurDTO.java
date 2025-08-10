package com.statistique_service.dto;
import lombok.Data;

@Data
public class AgriculteurDTO {
    private Integer id;
    private String nom;
    private String telephone;
    private String cin;
    private String codeABarre;
    private String adresse;
    private String positionMaps;

    private Integer gouvernoratId;
    private Integer delegationId;
    private Integer imadaId;
}