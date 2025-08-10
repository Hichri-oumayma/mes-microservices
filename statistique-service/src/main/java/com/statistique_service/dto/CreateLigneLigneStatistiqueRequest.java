package com.statistique_service.dto;

import lombok.Data;

@Data
public class CreateLigneLigneStatistiqueRequest {
    private int alimentId;
    private Integer quantitecalculer;
    private Integer quantitevalider;
	public int getAlimentId() {
		return alimentId;
	}
	public void setAlimentId(int alimentId) {
		this.alimentId = alimentId;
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
}