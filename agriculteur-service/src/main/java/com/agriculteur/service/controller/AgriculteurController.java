package com.agriculteur.service.controller;

import com.agriculteur.service.DTO.AgriculteurRequest;
import com.agriculteur.service.DTO.AgriculteurResponse;
import com.agriculteur.service.DTO.TestDTO;
import com.agriculteur.service.entity.Agriculteur;
import com.agriculteur.service.exception.ResourceNotFoundException;
import com.agriculteur.service.service.AgriculteurService;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/agriculteurs")
@RequiredArgsConstructor
public class AgriculteurController {
 @Autowired
    private  AgriculteurService service;

    // CREATE
    @PostMapping
    public ResponseEntity<Agriculteur> create(@RequestBody AgriculteurRequest request) {
        Agriculteur response = service.createAgriculteurWithLocation(request);
        return ResponseEntity.ok(response);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Agriculteur>> getAll() {
        return ResponseEntity.ok(service.getAllAgriculteurs());
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Agriculteur> getById(@PathVariable int id) {
        return service.getAgriculteurById(id)
            .map(ResponseEntity::ok)
            .orElseThrow(() -> new ResourceNotFoundException("Agriculteur non trouvé avec id " + id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Agriculteur> update(@PathVariable int id, @RequestBody Agriculteur updated) {
        return ResponseEntity.ok(service.updateAgriculteur(id, updated));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        service.deleteAgriculteur(id);
        return ResponseEntity.noContent().build();
    }

    // GET AGRICULTEUR WITH LOCATION & DISTRIBUTEUR
    @GetMapping(value = "/with-location/{id}", produces = "application/json")
    public ResponseEntity<?> getAgriculteurWithLocation(@PathVariable int id) {
        try {
            AgriculteurResponse response = service.getAgriculteurWithLocation(id);
            if (response == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Agriculteur non trouvé"));
            }
            return ResponseEntity.ok(response);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", "Erreur interne: " + e.getMessage()));
        }
    }


    // GET AGRICULTEUR WITH cin

    @GetMapping(value = "/cin/{cin}", produces = "application/json")
    public ResponseEntity<AgriculteurResponse> getAgriculteurByCin(@PathVariable String cin) {
        return ResponseEntity.ok(service.getAgriculteurByCin(cin));
    }

    @RestControllerAdvice
    public class GlobalExceptionHandler {

        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<Map<String, String>> handleNotFound(ResourceNotFoundException ex) {
            Map<String, String> error = new HashMap<>();
            error.put("error", ex.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }

    }
    @GetMapping("/test")
    public ResponseEntity<TestDTO> test() {
        return ResponseEntity.ok(new TestDTO("test ok"));
    }

}
