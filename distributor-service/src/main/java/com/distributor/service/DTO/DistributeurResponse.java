package com.distributor.service.DTO;

import com.distributor.service.entity.Distributeur;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DistributeurResponse {
	 private String nomprenom;
	    private String telephone;
	    private String adresse;
	    private String nomcommercial;
	    private String matriculefiscal;
	    private String autorisation;
	    private boolean etat;
	    private String login;
	    private String motdepasse;

	    private GouvernoratDTO gouvernorat;
	    private DelegationDTO delegation;
	    private ImadaDTO imada;
		public String getNomprenom() {
			return nomprenom;
		}
		public void setNomprenom(String nomprenom) {
			this.nomprenom = nomprenom;
		}
		public String getTelephone() {
			return telephone;
		}
		public void setTelephone(String telephone) {
			this.telephone = telephone;
		}
		public String getAdresse() {
			return adresse;
		}
		public void setAdresse(String adresse) {
			this.adresse = adresse;
		}
		public String getNomcommercial() {
			return nomcommercial;
		}
		public void setNomcommercial(String nomcommercial) {
			this.nomcommercial = nomcommercial;
		}
		public String getMatriculefiscal() {
			return matriculefiscal;
		}
		public void setMatriculefiscal(String matriculefiscal) {
			this.matriculefiscal = matriculefiscal;
		}
		public String getAutorisation() {
			return autorisation;
		}
		public void setAutorisation(String autorisation) {
			this.autorisation = autorisation;
		}
		public boolean isEtat() {
			return etat;
		}
		public void setEtat(boolean etat) {
			this.etat = etat;
		}
		public String getLogin() {
			return login;
		}
		public void setLogin(String login) {
			this.login = login;
		}
		public String getMotdepasse() {
			return motdepasse;
		}
		public void setMotdepasse(String motdepasse) {
			this.motdepasse = motdepasse;
		}
		public GouvernoratDTO getGouvernorat() {
			return gouvernorat;
		}
		public void setGouvernorat(GouvernoratDTO gouvernorat) {
			this.gouvernorat = gouvernorat;
		}
		public DelegationDTO getDelegation() {
			return delegation;
		}
		public void setDelegation(DelegationDTO delegation) {
			this.delegation = delegation;
		}
		public ImadaDTO getImada() {
			return imada;
		}
		public void setImada(ImadaDTO imada) {
			this.imada = imada;
		}
}