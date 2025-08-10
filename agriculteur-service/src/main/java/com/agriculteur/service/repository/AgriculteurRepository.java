package com.agriculteur.service.repository;

import com.agriculteur.service.entity.Agriculteur;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgriculteurRepository extends JpaRepository<Agriculteur, Integer> {

    // Tu peux ajouter ici des méthodes personnalisées si nécessaire
	Optional<Agriculteur> findByCin(String cin);
}
