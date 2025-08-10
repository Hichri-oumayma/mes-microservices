package com.statistique_service.repository;

import com.statistique_service.entity.Statistique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StatistiqueRepository extends JpaRepository<Statistique, Integer> {
    List<Statistique> findByAgriculteurId(Integer agriculteurId);
}
