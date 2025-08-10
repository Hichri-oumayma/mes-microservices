package com.statistique_service.dto;

	import java.time.LocalDateTime;
	import java.util.List;
	import lombok.Data;

	@Data
	public class CreateStatistiqueRequest {
	    private LocalDateTime date;
	    private boolean encours;
	    private int agriculteurId;
	    private Integer validerPar;
	    private Boolean valider;
	    private String pvdevalidation;
	    private String presence;

	    private List<CreateLigneStatistiqueRequest> lignes;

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

		public int getAgriculteurId() {
			return agriculteurId;
		}

		public void setAgriculteurId(int agriculteurId) {
			this.agriculteurId = agriculteurId;
		}

		public Integer getValiderPar() {
			return validerPar;
		}

		public void setValiderPar(Integer validerPar) {
			this.validerPar = validerPar;
		}

		public Boolean getValider() {
			return valider;
		}

		public void setValider(Boolean valider) {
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

		public List<CreateLigneStatistiqueRequest> getLignes() {
			return lignes;
		}

		public void setLignes(List<CreateLigneStatistiqueRequest> lignes) {
			this.lignes = lignes;
		}

	}
