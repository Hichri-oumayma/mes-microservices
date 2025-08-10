package com.localisationservice.controllers;

import com.localisationservice.entity.Imada;
import com.localisationservice.services.ImadaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/imadas")
public class ImadaController {

    @Autowired
    private ImadaService imadaService;

    @GetMapping
    public List<Imada> getAll() {
        return imadaService.getAllImadas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Imada> getImadaById(@PathVariable int id) {
        try {
            Imada imada = imadaService.getImadaById(id);
            return ResponseEntity.ok(imada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public Imada create(@RequestBody Imada imada) {
        return imadaService.saveImada(imada);
    }
}
