package com.statistique_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lignelignestatistiques")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LigneLigneStatistique {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idLigneLigneStat;

    private Integer quantitecalculer;
    private Integer quantitevalider;

    private Integer alimentId;

    @ManyToOne
    @JoinColumn(name = "ligne_statistique_id") // adapte ce nom si ta colonne s'appelle autrement
    private LigneStatistique ligneStatistique;

	
	public Integer getId_ligne_lignestat() {
	    return idLigneLigneStat;
	}

	public void setId_ligne_lignestat(Integer id_ligne_lignestat) {
		this.idLigneLigneStat = id_ligne_lignestat;
	}

	public Integer getQuantitecalculer() {
		return quantitecalculer;
	}

	public void setQuantitecalculer(Integer quantitecalculer) {
		this.quantitecalculer = quantitecalculer;
	}

	public Integer getQuantitevalider() {
		return quantitevalider;
	}

	public void setQuantitevalider(Integer quantitevalider) {
		this.quantitevalider = quantitevalider;
	}

	public Integer getAlimentId() {
		return alimentId;
	}

	public void setAlimentId(Integer alimentId) {
		this.alimentId = alimentId;
	}

	public LigneStatistique getLigneStatistique() {
		return ligneStatistique;
	}

	public void setLigneStatistique(LigneStatistique ligneStatistique) {
		this.ligneStatistique = ligneStatistique;
	}
}
