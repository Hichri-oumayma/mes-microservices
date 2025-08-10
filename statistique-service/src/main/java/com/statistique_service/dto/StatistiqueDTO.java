package com.statistique_service.dto;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class StatistiqueDTO {
    private Integer idStatistique;
    private LocalDateTime date;
    private boolean encours;
    private boolean valider;
    private String pvdevalidation;
    private String presence;
    private Integer agriculteurId;
    private Integer validerPar;

    private List<LigneStatistiqueDTO> lignesStatistiques;

	public Integer getIdStatistique() {
		return idStatistique;
	}

	public void setIdStatistique(Integer idStatistique) {
		this.idStatistique = idStatistique;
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

	public Integer getValiderPar() {
		return validerPar;
	}

	public void setValiderPar(Integer validerPar) {
		this.validerPar = validerPar;
	}

	public List<LigneStatistiqueDTO> getLignesStatistiques() {
		return lignesStatistiques;
	}

	public void setLignesStatistiques(List<LigneStatistiqueDTO> lignesStatistiques) {
		this.lignesStatistiques = lignesStatistiques;
	}
    
}
