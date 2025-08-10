package com.alimentation.service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alimentation.service.entity.Aliment;
import com.alimentation.service.entity.Consommation;
import com.alimentation.service.repository.AlimentRepository;
import com.alimentation.service.repository.ConsommationRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ConsommationService {

    @Autowired
    private ConsommationRepository consommationRepository;

    @Autowired
    private AlimentRepository alimentRepository;

    public List<Consommation> getAllConsommations() {
        return consommationRepository.findAll();
    }

    public Optional<Consommation> getConsommationById(Integer id) {
        return consommationRepository.findById(id);
    }

    public Consommation createConsommation(Consommation consommation) {
        return consommationRepository.save(consommation);
    }

    public Consommation updateConsommation(Consommation consommation) {
        return consommationRepository.save(consommation);
    }

    public void deleteConsommation(Integer id) {
        consommationRepository.deleteById(id);
    }
   

    public List<Consommation> getConsommationsByAnimalId(Integer animalId) {
        return consommationRepository.findByAnimalIdanimal(animalId);
    }

    public List<Consommation> getConsommationsByAlimentId(Integer alimentId) {
        return consommationRepository.findByAlimentIdAliment(alimentId);
    }

    public List<Aliment> getAlimentsByAnimalId(Integer animalId) {
        List<Consommation> consommations = consommationRepository.findByAnimalIdanimal(animalId);
        return consommations.stream()
                .map(Consommation::getAliment)
                .distinct()
                .toList();
    }
    
    public Double getTotalQuantiteByAnimal(Integer animalId) {
    	Double result = consommationRepository.getTotalQuantiteByAnimal(animalId);
    	return result != null ? result : 0.0;
    	}

    	public Double getTotalQuantiteByAliment(Integer alimentId) {
    	Double result = consommationRepository.getTotalQuantiteByAliment(alimentId);
    	return result != null ? result : 0.0;
    	}

}
