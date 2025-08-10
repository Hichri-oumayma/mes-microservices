package com.localisationservice.controllers;

import com.localisationservice.entity.Gouvernorat;
import com.localisationservice.services.GouvernoratService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gouvernorats")
public class GouvernoratController {

    @Autowired
    private GouvernoratService gouvernoratService;

    @GetMapping
    public List<Gouvernorat> getAll() {
        return gouvernoratService.getAllGouvernorats();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Gouvernorat> getGouvernoratById(@PathVariable int id) {
        Gouvernorat gouvernorat = gouvernoratService.getGouvernoratById(id);
        if (gouvernorat != null) {
            return ResponseEntity.ok(gouvernorat);
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
    

    @PostMapping
    public Gouvernorat create(@RequestBody Gouvernorat gouvernorat) {
        return gouvernoratService.saveGouvernorat(gouvernorat);
    }
}
