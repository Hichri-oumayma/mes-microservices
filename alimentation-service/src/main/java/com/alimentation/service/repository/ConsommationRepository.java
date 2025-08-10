package com.alimentation.service.repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.alimentation.service.entity.Consommation;
@Repository
public interface ConsommationRepository extends JpaRepository<Consommation, Integer> {

    List<Consommation> findByAnimalIdanimal(Integer idanimal);

    List<Consommation> findByAlimentIdAliment(Integer idAliment);

    @Query("SELECT SUM(c.quantite) FROM Consommation c WHERE c.animal.idanimal = :animalId")
    Double getTotalQuantiteByAnimal(@Param("animalId") Integer animalId);

    @Query("SELECT SUM(c.quantite) FROM Consommation c WHERE c.aliment.idAliment = :alimentId")  // corrigé ici
    Double getTotalQuantiteByAliment(@Param("alimentId") Integer alimentId);

}
