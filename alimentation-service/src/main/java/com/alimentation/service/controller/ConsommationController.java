package com.alimentation.service.controller;
import com.alimentation.service.entity.Aliment;
import com.alimentation.service.entity.Consommation;
import com.alimentation.service.service.AlimentService;
import com.alimentation.service.service.AnimalService;
import com.alimentation.service.service.ConsommationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/consommations")
public class ConsommationController {

    @Autowired
    private ConsommationService consommationService;

    @GetMapping
    public List<Consommation> getAllConsommations() {
        return consommationService.getAllConsommations();
    }

    @PostMapping
    public Consommation createConsommation(@RequestBody Consommation consommation) {
        return consommationService.createConsommation(consommation);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Consommation> getConsommationById(@PathVariable int id) {
        return consommationService.getConsommationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void deleteConsommation(@PathVariable int id) {
        consommationService.deleteConsommation(id);
    }


    @GetMapping("/animal/{id}")
    public ResponseEntity<List<Consommation>> getConsommationsByAnimal(@PathVariable Integer id) {
        return ResponseEntity.ok(consommationService.getConsommationsByAnimalId(id));
    }

    @GetMapping("/aliment/{id}")
    public ResponseEntity<List<Consommation>> getConsommationsByAliment(@PathVariable Integer id) {
        return ResponseEntity.ok(consommationService.getConsommationsByAlimentId(id));
    }

    @GetMapping("/aliments/by-animal/{id}")
    public ResponseEntity<List<Aliment>> getAlimentsByAnimalId(@PathVariable Integer id) {
        return ResponseEntity.ok(consommationService.getAlimentsByAnimalId(id));
    }
    @GetMapping("/stats/total-animal/{id}")
    public ResponseEntity<Double> getTotalQuantiteByAnimal(@PathVariable Integer id) {
    return ResponseEntity.ok(consommationService.getTotalQuantiteByAnimal(id));
    }

    @GetMapping("/stats/total-aliment/{id}")
    public ResponseEntity<Double> getTotalQuantiteByAliment(@PathVariable Integer id) {
    return ResponseEntity.ok(consommationService.getTotalQuantiteByAliment(id));
    }

}
