package com.alimentation.service.controller;
import com.alimentation.service.entity.Aliment;
import com.alimentation.service.service.AlimentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aliments")
public class AlimentController {

    @Autowired
    private AlimentService alimentService;

    @GetMapping
    public List<Aliment> getAllAliments() {
        return alimentService.getAllAliments();
    }

    @PostMapping
    public Aliment createAliment(@RequestBody Aliment aliment) {
        return alimentService.createAliment(aliment);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aliment> getAlimentById(@PathVariable int id) {
        return alimentService.getAlimentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void deleteAliment(@PathVariable int id) {
        alimentService.deleteAliment(id);
    }
    @GetMapping("/test")
    public String test() {
        return "test OK";
    }

}