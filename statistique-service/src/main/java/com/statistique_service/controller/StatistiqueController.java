package com.statistique_service.controller;

import com.statistique_service.dto.*;
import com.statistique_service.entity.Statistique;
import com.statistique_service.service.StatistiqueService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/statistiques")
@Validated
public class StatistiqueController {

    @Autowired
    private StatistiqueService statistiqueService;

    // GET /api/statistiques/{id} - récupérer une statistique simple
    @GetMapping("/{id}")
    public ResponseEntity<StatistiqueDTO> getStatistiqueById(@PathVariable int id) {
        StatistiqueDTO statDto = statistiqueService.getStatistiqueById(id);
        return ResponseEntity.ok(statDto);
    }

    // GET /api/statistiques/{id}/details - récupérer une statistique complète avec détails
    @GetMapping("/{id}/details")
    public ResponseEntity<StatistiqueDetailsDTO> getStatistiqueWithDetails(@PathVariable int id) {
        StatistiqueDetailsDTO detailsDTO = statistiqueService.getStatistiqueWithDetails(id);
        return ResponseEntity.ok(detailsDTO);
    }

    // POST /api/statistiques - créer une nouvelle statistique
    @PostMapping
    public ResponseEntity<Statistique> createStatistique(@Validated @RequestBody CreateStatistiqueRequest request) {
        Statistique newStatistique = statistiqueService.createStatistique(request);
        return new ResponseEntity<>(newStatistique, HttpStatus.CREATED);
    }

    // OPTIONNEL : GET /api/statistiques - liste de toutes les statistiques
    @GetMapping
    public ResponseEntity<List<StatistiqueDTO>> getAllStatistiques() {
        List<StatistiqueDTO> statistiques = statistiqueService.getAllStatistiques();
        return ResponseEntity.ok(statistiques);
    }

    // OPTIONNEL : DELETE /api/statistiques/{id} - supprimer une statistique
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStatistique(@PathVariable int id) {
        statistiqueService.deleteStatistique(id);
        return ResponseEntity.noContent().build();
    }

    // Gérer les erreurs (exemple simple)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleNotFound(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
