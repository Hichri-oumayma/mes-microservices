package com.agriculteur.service.DTO;

import com.agriculteur.service.entity.Agriculteur;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AgriculteurResponse {

    private Integer id;
    private String nom;
    private String telephone;
    private String cin;
    private String codeABarre;
    private String adresse;
    private String positionMaps;

    private GouvernoratDTO gouvernorat;
    private DelegationDTO delegation;
    private ImadaDTO imada;
    private DistributeurDTO distributeur;

    // Constructeur personnalisé depuis une entité Agriculteur + DTOs associés
   

    public AgriculteurResponse(Agriculteur agriculteur, GouvernoratDTO gouv, DelegationDTO del, ImadaDTO imada, DistributeurDTO dist) {
        this.id = agriculteur.getId();
        this.nom = agriculteur.getNom();
        this.telephone = agriculteur.getTelephone();
        this.cin = agriculteur.getCin();
        this.codeABarre = agriculteur.getCodeABarre();
        this.adresse = agriculteur.getAdresse();
        this.positionMaps = agriculteur.getPositionMaps();
        this.gouvernorat = gouv;
        this.delegation = del;
        this.imada = imada;
        this.distributeur = dist;
    }

	public AgriculteurResponse(Integer id, String nom, String telephone, String cin, String codeABarre, String adresse,
			String positionMaps, GouvernoratDTO gouvernorat, DelegationDTO delegation, ImadaDTO imada,
			DistributeurDTO distributeur) {
		super();
		this.id = id;
		this.nom = nom;
		this.telephone = telephone;
		this.cin = cin;
		this.codeABarre = codeABarre;
		this.adresse = adresse;
		this.positionMaps = positionMaps;
		this.gouvernorat = gouvernorat;
		this.delegation = delegation;
		this.imada = imada;
		this.distributeur = distributeur;
	}


    
    
}
