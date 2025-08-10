package com.distributor.service.controller;

import com.distributor.service.DTO.DistributeurResponse;
import com.distributor.service.entity.Distributeur;
import com.distributor.service.service.DistributeurService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/distributeurs")
public class DistributeurController {

    @Autowired
    private DistributeurService service;

    @GetMapping
    public List<Distributeur> getAll() {
        return service.getAllDistributeurs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Distributeur> getById(@PathVariable int id) {
        Optional<Distributeur> distributeur = service.getDistributeurById(id);
        return distributeur
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/with-location/{id}")
    public ResponseEntity<DistributeurResponse> getDistributeurWithLocation(@PathVariable int id) {
        System.out.println(">> Fetching distributeur with location, id = " + id);
        DistributeurResponse response = service.getDistributeurWithLocation(id);
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public Distributeur create(@RequestBody Distributeur d) {
        return service.createDistributeur(d);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        boolean deleted = (boolean) service.deleteDistributeur(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Distributeur> update(@PathVariable int id, @RequestBody Distributeur d) {
        Distributeur updated = service.updateDistributeur(id, d);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }
}
