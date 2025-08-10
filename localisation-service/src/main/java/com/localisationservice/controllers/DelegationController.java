package com.localisationservice.controllers;

import com.localisationservice.entity.Delegation;
import com.localisationservice.services.DelegationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/delegations")
public class DelegationController {

    @Autowired
    private DelegationService delegationService;

    @GetMapping
    public List<Delegation> getAll() {
        return delegationService.getAllDelegations();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Delegation> getDelegationById(@PathVariable int id) {
        try {
            Delegation delegation = delegationService.getDelegationById(id);
            return ResponseEntity.ok(delegation);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public Delegation create(@RequestBody Delegation delegation) {
        return delegationService.saveDelegation(delegation);
    }
}
