package com.localisationservice.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.localisationservice.entity.Delegation;
import com.localisationservice.repositories.DelegationRepository;

@Service
public class DelegationService {

    @Autowired
    private DelegationRepository delegationRepository;

    public List<Delegation> getAllDelegations() {
        return delegationRepository.findAll();
    }

    public Delegation saveDelegation(Delegation d) {
        return delegationRepository.save(d);
    }

    public Delegation getDelegationById(int id) {
        return delegationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Delegation non trouvée avec l'ID : " + id));
    }
}
