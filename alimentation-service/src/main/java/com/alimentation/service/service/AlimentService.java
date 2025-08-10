package com.alimentation.service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alimentation.service.entity.Aliment;
import com.alimentation.service.repository.AlimentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AlimentService {

    @Autowired
    private AlimentRepository alimentRepository;

    public List<Aliment> getAllAliments() {
        return alimentRepository.findAll();
    }

    public Optional<Aliment> getAlimentById(Integer id) {
        return alimentRepository.findById(id);
    }

    public Aliment createAliment(Aliment aliment) {
        return alimentRepository.save(aliment);
    }

    public Aliment updateAliment(Aliment aliment) {
        return alimentRepository.save(aliment);
    }

    public void deleteAliment(Integer id) {
        alimentRepository.deleteById(id);
    }
}
