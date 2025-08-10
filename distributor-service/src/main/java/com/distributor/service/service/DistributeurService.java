package com.distributor.service.service;
import com.distributor.service.entity.Distributeur;
import com.distributor.service.exception.ResourceNotFoundException;
import com.distributor.service.repository.DistributeurRepository;
import com.localisationservice.entity.Delegation;
import com.localisationservice.entity.Imada;
import com.localisationservice.entity.Gouvernorat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.distributor.service.DTO.DelegationDTO;
import com.distributor.service.DTO.GouvernoratDTO;
import com.distributor.service.DTO.ImadaDTO;
import com.distributor.service.DTO.DistributeurResponse;
import com.distributor.service.feignclient.LocationClient;

@Service
public class DistributeurService {
    @Autowired
    private DistributeurRepository repository;
    public List<Distributeur> getAllDistributeurs() {
        return repository.findAll();
    }
    public Optional<Distributeur> getDistributeurById(int id) {
        return repository.findById(id);
    }
    public Distributeur createDistributeur(Distributeur d) {
        return repository.save(d);
    }
    public boolean deleteDistributeur(int id) {
        repository.deleteById(id);
		return false;
    }
    public Distributeur updateDistributeur(int id, Distributeur newData) {
        return repository.findById(id).map(d -> {
            d.setNomprenom(newData.getNomprenom());
            d.setTelephone(newData.getTelephone());
            d.setAdresse(newData.getAdresse());
            d.setNomcommercial(newData.getNomcommercial());
            d.setMatriculefiscal(newData.getMatriculefiscal());
            d.setAutorisation(newData.getAutorisation());
            d.setEtat(newData.getEtat());
            d.setLogin(newData.getLogin());
            d.setMotdepasse(newData.getMotdepasse());
            d.setGouvernoratId(newData.getGouvernoratId());
            d.setDelegationId(newData.getDelegationId());
            d.setImadaId(newData.getImadaId());
            return repository.save(d);
        }).orElseThrow(() -> new ResourceNotFoundException("Distributeur non trouvé avec id " + id));
    }
    @Autowired
    private LocationClient locationClient;

    public DistributeurResponse getDistributeurWithLocation(int id) {
        Distributeur distributeur = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Distributeur non trouvé avec id " + id));

        System.out.println("delegationId: " + distributeur.getDelegationId());
        System.out.println("imadaId: " + distributeur.getImadaId());

        GouvernoratDTO gouv = locationClient.getGouvernorat(distributeur.getGouvernoratId());
        DelegationDTO del = locationClient.getDelegation(distributeur.getDelegationId());
        ImadaDTO imada = locationClient.getImada(distributeur.getImadaId());

        System.out.println("Gouvernorat reçu: " + gouv);
        System.out.println("Delegation reçu: " + del);
        System.out.println("Imada reçu: " + imada);

        DistributeurResponse response = new DistributeurResponse();
        response.setNomprenom(distributeur.getNomprenom());
        response.setTelephone(distributeur.getTelephone());
        response.setAdresse(distributeur.getAdresse());
        response.setNomcommercial(distributeur.getNomcommercial());
        response.setMatriculefiscal(distributeur.getMatriculefiscal());
        response.setAutorisation(distributeur.getAutorisation());
        response.setEtat(distributeur.getEtat());
        response.setLogin(distributeur.getLogin());
        response.setMotdepasse(distributeur.getMotdepasse());

        response.setGouvernorat(gouv);
        response.setDelegation(del);
        response.setImada(imada);

        return response;
    }
    public Distributeur createDistributeurWithLocation(DistributeurRequest request) {
        // 1. Appeler le service localisation pour ajouter ou mettre à jour Gouvernorat
        GouvernoratDTO gouv = locationClient.saveGouvernorat(request.getGouvernorat());
        // 2. Pareil pour Delegation
        DelegationDTO del = locationClient.saveDelegation(request.getDelegation());
        // 3. Pareil pour Imada
        ImadaDTO imada = locationClient.saveImada(request.getImada());

        // 4. Construire le Distributeur avec les IDs récupérés
        Distributeur distributeur = new Distributeur();
        distributeur.setNomprenom(request.getNomprenom());
        distributeur.setTelephone(request.getTelephone());
        distributeur.setAdresse(request.getAdresse());
        distributeur.setNomcommercial(request.getNomcommercial());
        distributeur.setMatriculefiscal(request.getMatriculefiscal());
        distributeur.setAutorisation(request.getAutorisation());
        distributeur.setEtat(request.isEtat());
        distributeur.setLogin(request.getLogin());
        distributeur.setMotdepasse(request.getMotdepasse());

        distributeur.setGouvernoratId(gouv.getId());
        distributeur.setDelegationId(del.getIddelegation());
        distributeur.setImadaId(imada.getId_imada());

        // 5. Sauvegarder le distributeur localement
        return repository.save(distributeur);
    }



}
