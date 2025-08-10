package com.agriculteur.service.service;

import com.agriculteur.service.DTO.*;
import com.agriculteur.service.entity.Agriculteur;
import com.agriculteur.service.exception.ResourceNotFoundException;
import com.agriculteur.service.feignclient.DistributeurClient;
import com.agriculteur.service.feignclient.LocationClient;
import com.agriculteur.service.repository.AgriculteurRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AgriculteurService {

    @Autowired
    private AgriculteurRepository repository;

    @Autowired
    private LocationClient locationClient;

    @Autowired
    private DistributeurClient distributeurClient;

    // Récupérer tous les agriculteurs
    public List<Agriculteur> getAllAgriculteurs() {
        return repository.findAll();
    }

    // Récupérer un agriculteur par ID
    public Optional<Agriculteur> getAgriculteurById(int id) {
        return repository.findById(id);
    }

    // Supprimer
    public boolean deleteAgriculteur(int id) {
        repository.deleteById(id);
        return true;
    }

    // Créer simple
    public Agriculteur createAgriculteur(Agriculteur agriculteur) {
        return repository.save(agriculteur);
    }

    // Mise à jour
    public Agriculteur updateAgriculteur(int id, Agriculteur newData) {
        return repository.findById(id).map(a -> {
            a.setNom(newData.getNom());
            a.setTelephone(newData.getTelephone());
            a.setCin(newData.getCin());
            a.setAdresse(newData.getAdresse());
            a.setCodeABarre(newData.getCodeABarre());
            a.setPositionMaps(newData.getPositionMaps());
            a.setGouvernoratsIdGouvernorat(newData.getGouvernoratsIdGouvernorat());
            a.setDelegationsIddelegation(newData.getIdDelegation());
            a.setImadasIdImada(newData.getId_imada());
            a.setDistributeurId(newData.getDistributeurId());
            return repository.save(a);
        }).orElseThrow(() -> new ResourceNotFoundException("Agriculteur non trouvé avec id " + id));
    }

    // Renvoyer un agriculteur enrichi
    public AgriculteurResponse getAgriculteurWithLocation(int id) {
        Agriculteur agriculteur = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agriculteur non trouvé avec l'ID : " + id));

        GouvernoratDTO gouvernorat = locationClient.getGouvernorat(agriculteur.getGouvernoratsIdGouvernorat());
        DelegationDTO delegation = locationClient.getDelegation(agriculteur.getIdDelegation());
        ImadaDTO imada = locationClient.getImada(agriculteur.getId_imada());
        DistributeurDTO distributeur = distributeurClient.getDistributeur(agriculteur.getDistributeurId());

        return new AgriculteurResponse(agriculteur, gouvernorat, delegation, imada, distributeur);
    }




    
    
    public Agriculteur createAgriculteurWithLocation(AgriculteurRequest request) {
        GouvernoratDTO gouv = locationClient.getGouvernorat(request.getGouvernoratId());
        DelegationDTO del = locationClient.getDelegation(request.getDelegationId());
        ImadaDTO imada = locationClient.getImada(request.getImadaId());

        Agriculteur agriculteur = new Agriculteur();
        agriculteur.setNom(request.getNom());
        agriculteur.setTelephone(request.getTelephone());
        agriculteur.setCin(request.getCin());
        agriculteur.setAdresse(request.getAdresse());
        agriculteur.setCodeABarre(request.getCodeABarre());
        agriculteur.setPositionMaps(request.getPositionMaps());

        agriculteur.setGouvernoratsIdGouvernorat(gouv.getId());
        agriculteur.setDelegationsIddelegation(del.getIdDelegation());
        agriculteur.setImadasIdImada(imada.getId_imada());
        agriculteur.setDistributeurId(request.getDistributeurId());

        return repository.save(agriculteur);
    }
    
    public AgriculteurResponse getAgriculteurByCin(String cin) {
        Agriculteur agriculteur = repository.findByCin(cin)
            .orElseThrow(() -> new ResourceNotFoundException("Agriculteur avec CIN " + cin + " introuvable"));

        GouvernoratDTO gouv = locationClient.getGouvernorat(agriculteur.getGouvernoratsIdGouvernorat());
        DelegationDTO del = locationClient.getDelegation(agriculteur.getIdDelegation());
        ImadaDTO imada = locationClient.getImada(agriculteur.getId_imada());
        DistributeurDTO dist = distributeurClient.getDistributeur(agriculteur.getDistributeurId());

        return new AgriculteurResponse(
            agriculteur.getId(),
            agriculteur.getNom(),
            agriculteur.getTelephone(),
            agriculteur.getCin(),
            agriculteur.getCodeABarre(),
            agriculteur.getAdresse(),
            agriculteur.getPositionMaps(),
            gouv,
            del,
            imada,
            dist
        );
    }


}
