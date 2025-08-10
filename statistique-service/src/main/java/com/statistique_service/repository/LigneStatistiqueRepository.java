package com.statistique_service.repository;

import com.statistique_service.entity.LigneStatistique;
import com.statistique_service.entity.Statistique;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LigneStatistiqueRepository extends JpaRepository<LigneStatistique, Integer> {
    List<LigneStatistique> findByStatistique(Statistique statistique);
}
