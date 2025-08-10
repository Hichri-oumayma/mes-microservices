package com.statistique_service.service;
import com.statistique_service.dto.*;
import com.statistique_service.entity.LigneLigneStatistique;
import com.statistique_service.entity.LigneStatistique;
import com.statistique_service.entity.Statistique;
import com.statistique_service.feignclient.AgriculteurClient;
import com.statistique_service.feignclient.AlimentationClient;
import com.statistique_service.mapper.StatistiqueMapper;
import com.statistique_service.repository.LigneLigneStatistiqueRepository;
import com.statistique_service.repository.LigneStatistiqueRepository;
import com.statistique_service.repository.StatistiqueRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class StatistiqueService {

    @Autowired
    private StatistiqueRepository statistiqueRepository;

    @Autowired
    private LigneStatistiqueRepository ligneStatistiqueRepository;

    @Autowired
    private LigneLigneStatistiqueRepository ligneLigneStatistiqueRepository;

    @Autowired
    private AgriculteurClient agriculteurClient;

    @Autowired
    private AlimentationClient alimentationClient;

    public StatistiqueDTO getStatistiqueById(int id) {
        Statistique stat = statistiqueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Statistique non trouvée avec ID : " + id));
        return StatistiqueMapper.toStatistiqueDTO(stat);
    }

    @Transactional
    public Statistique createStatistique(CreateStatistiqueRequest request) {
        Statistique statistique = new Statistique();
        statistique.setDate(request.getDate());
        statistique.setEncours(request.isEncours());
        statistique.setAgriculteurId(request.getAgriculteurId());
        statistique.setValiderpar(request.getValiderPar());
        statistique.setValider(request.getValider() != null ? request.getValider() : false);
        statistique.setPvdevalidation(request.getPvdevalidation());
        statistique.setPresence(request.getPresence());

        List<LigneStatistique> lignes = new ArrayList<>();

        for (CreateLigneStatistiqueRequest ligneReq : request.getLignes()) {
            LigneStatistique ligne = new LigneStatistique();
            ligne.setNombre(ligneReq.getNombre());
            ligne.setAnimalId(ligneReq.getAnimalId());
            ligne.setStatistique(statistique);

            List<LigneLigneStatistique> sousLignes = new ArrayList<>();
            for (CreateLigneLigneStatistiqueRequest sousLigneReq : ligneReq.getSousLignes()) {
                LigneLigneStatistique sousLigne = new LigneLigneStatistique();
                sousLigne.setAlimentId(sousLigneReq.getAlimentId());
                sousLigne.setQuantitecalculer(sousLigneReq.getQuantitecalculer());
                sousLigne.setQuantitevalider(sousLigneReq.getQuantitevalider());
                sousLigne.setLigneStatistique(ligne);
                sousLignes.add(sousLigne);
            }

            ligne.setLigneLigneStatistiques(sousLignes);
            lignes.add(ligne);
        }

        statistique.setLignes(lignes);
        return statistiqueRepository.save(statistique);
    }

    public StatistiqueDetailsDTO getStatistiqueWithDetails(int id) {
        Statistique stat = statistiqueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Statistique introuvable avec ID : " + id));

        AgriculteurDTO agriculteur = agriculteurClient.getAgriculteurById(stat.getAgriculteurId());

        List<LigneStatistique> lignesEntities = ligneStatistiqueRepository.findByStatistique(stat);


        List<LigneStatistiqueDTO> lignes = lignesEntities.stream().map(ligne -> {
            AnimalDTO animal = alimentationClient.getAnimalById(ligne.getAnimalId());

            List<LigneLigneStatistiqueDTO> sousLignes = ligneLigneStatistiqueRepository
                    .findByLigneStatistique(ligne)
                    .stream().map(sous -> {
                        AlimentDTO aliment = alimentationClient.getAlimentById(sous.getAlimentId());
                        return new LigneLigneStatistiqueDTO();
                    }).toList();

            return new LigneStatistiqueDTO(
                    ligne.getIdLignestat(),
                    ligne.getNombre(),
                    animal,
                    sousLignes
            );
        }).toList();

        return new StatistiqueDetailsDTO(
                stat.getId_statistique(),
                stat.getDate(),
                stat.isEncours(),
                stat.isValider(),
                stat.getPvdevalidation(),
                stat.getPresence(),
                agriculteur,
                lignes
        );
    }

    public List<StatistiqueDTO> getAllStatistiques() {
        return statistiqueRepository.findAll()
                .stream()
                .map(StatistiqueMapper::toStatistiqueDTO)
                .toList();
    }

    public void deleteStatistique(int id) {
        Statistique stat = statistiqueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Statistique non trouvée avec ID : " + id));
        statistiqueRepository.delete(stat);
    }
}
