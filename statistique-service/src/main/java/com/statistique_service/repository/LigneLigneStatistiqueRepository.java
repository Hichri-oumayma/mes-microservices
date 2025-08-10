package com.statistique_service.repository;

import com.statistique_service.entity.LigneLigneStatistique;
import com.statistique_service.entity.LigneStatistique;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LigneLigneStatistiqueRepository extends JpaRepository<LigneLigneStatistique, Integer> {
    List<LigneLigneStatistique> findByLigneStatistique(LigneStatistique ligneStatistique);
}
