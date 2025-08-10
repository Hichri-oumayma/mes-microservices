package com.localisationservice.services;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.localisationservice.entity.Gouvernorat;
import com.localisationservice.repositories.GouvernoratRepository;
@Service
public class GouvernoratService {

    @Autowired
    private GouvernoratRepository gouvernoratRepository;

    public List<Gouvernorat> getAllGouvernorats() {
        return gouvernoratRepository.findAll();
    }

    public Gouvernorat saveGouvernorat(Gouvernorat g) {
        return gouvernoratRepository.save(g);
    }
   

    public Gouvernorat getGouvernoratById(int id) {
        return gouvernoratRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gouvernorat non trouvé avec l'ID : " + id));
    }

}
