package com.statistique_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "lignesstatistiques")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LigneStatistique {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idLignestat;

    private Integer nombre;

    @Column(name = "animaux_idanimal")
    private Integer animalId;

    @ManyToOne
    @JoinColumn(name = "statistiques_id_statistique")
    private Statistique statistique;

    @OneToMany(mappedBy = "ligneStatistique", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneLigneStatistique> ligneLigneStatistiques;

    public Integer getIdLignestat() {
        return idLignestat;
    }

	public Integer getNombre() {
		return nombre;
	}

	public void setNombre(Integer nombre) {
		this.nombre = nombre;
	}

	public Integer getAnimalId() {
		return animalId;
	}

	public void setAnimalId(Integer animalId) {
		this.animalId = animalId;
	}

	public Statistique getStatistique() {
		return statistique;
	}

	public void setStatistique(Statistique statistique) {
		this.statistique = statistique;
	}

	public List<LigneLigneStatistique> getLigneLigneStatistiques() {
		return ligneLigneStatistiques;
	}

	public void setLigneLigneStatistiques(List<LigneLigneStatistique> ligneLigneStatistiques) {
		this.ligneLigneStatistiques = ligneLigneStatistiques;
	}
	
}
