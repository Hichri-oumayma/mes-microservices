package com.localisationservice.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.localisationservice.entity.Imada;
import com.localisationservice.repositories.ImadaRepository;

@Service
public class ImadaService {

    @Autowired
    private ImadaRepository imadaRepository;

    public List<Imada> getAllImadas() {
        return imadaRepository.findAll();
    }

    public Imada saveImada(Imada i) {
        return imadaRepository.save(i);
    }

    public Imada getImadaById(int id) {
        return imadaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Imada non trouvé avec l'ID : " + id));
    }
}
