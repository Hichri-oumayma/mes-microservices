package com.statistique_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "statistiques")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Statistique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_statistique;

    private LocalDateTime date;

    private boolean encours;

    private Integer validerpar;

    private boolean valider = false;

    private String pvdevalidation;

    private String presence;

    @Column(name = "agriculteurs_idagriculteurs")
    private Integer agriculteurId;

    @OneToMany(mappedBy = "statistique", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneStatistique> lignes;

	public Integer getId_statistique() {
		return id_statistique;
	}

	public void setId_statistique(Integer id_statistique) {
		this.id_statistique = id_statistique;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	public boolean isEncours() {
		return encours;
	}

	public void setEncours(boolean encours) {
		this.encours = encours;
	}

	public Integer getValiderpar() {
		return validerpar;
	}

	public void setValiderpar(Integer validerpar) {
		this.validerpar = validerpar;
	}

	public boolean isValider() {
		return valider;
	}

	public void setValider(boolean valider) {
		this.valider = valider;
	}

	public String getPvdevalidation() {
		return pvdevalidation;
	}

	public void setPvdevalidation(String pvdevalidation) {
		this.pvdevalidation = pvdevalidation;
	}

	public String getPresence() {
		return presence;
	}

	public void setPresence(String presence) {
		this.presence = presence;
	}

	public Integer getAgriculteurId() {
		return agriculteurId;
	}

	public void setAgriculteurId(Integer agriculteurId) {
		this.agriculteurId = agriculteurId;
	}

	public List<LigneStatistique> getLignes() {
		return lignes;
	}

	public void setLignes(List<LigneStatistique> lignes) {
		this.lignes = lignes;
	}


}
