package com.statistique_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StatistiqueDetailsDTO {
    private Integer id;
    private LocalDateTime date;
    private boolean encours;
    private boolean valider;
    private String pvdevalidation;
    private String presence;
    private AgriculteurDTO agriculteur;
    private List<LigneStatistiqueDTO> lignes;
		public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public StatistiqueDetailsDTO(Integer id, LocalDateTime date, boolean encours, boolean valider,
			String pvdevalidation, String presence, AgriculteurDTO agriculteur, List<LigneStatistiqueDTO> lignes) {
		super();
		this.id = id;
		this.date = date;
		this.encours = encours;
		this.valider = valider;
		this.pvdevalidation = pvdevalidation;
		this.presence = presence;
		this.agriculteur = agriculteur;
		this.lignes = lignes;
	}
}
