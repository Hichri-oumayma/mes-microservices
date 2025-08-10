package com.statistique_service.mapper;

import com.statistique_service.dto.*;
import com.statistique_service.entity.*;

import java.util.stream.Collectors;

public class StatistiqueMapper {

    public static StatistiqueDTO toStatistiqueDTO(Statistique stat) {
        StatistiqueDTO dto = new StatistiqueDTO();
        dto.setIdStatistique(stat.getId_statistique());
        dto.setDate(stat.getDate());
        dto.setEncours(stat.isEncours());
        dto.setValider(stat.isValider());
        dto.setPvdevalidation(stat.getPvdevalidation());
        dto.setPresence(stat.getPresence());
        dto.setAgriculteurId(stat.getAgriculteurId());
        dto.setValiderPar(stat.getValiderpar());

        if (stat.getLignes() != null) {
            dto.setLignesStatistiques(stat.getLignes().stream()
                    .map(StatistiqueMapper::toLigneStatistiqueDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    public static LigneStatistiqueDTO toLigneStatistiqueDTO(LigneStatistique ligne) {
        LigneStatistiqueDTO dto = new LigneStatistiqueDTO();
        dto.setIdLigneStat(ligne.getIdLignestat());
        dto.setNombre(ligne.getNombre());

        // Remplir un objet AnimalDTO minimal avec uniquement l’ID
        AnimalDTO animalDTO = new AnimalDTO();
        animalDTO.setId(ligne.getAnimalId());
        dto.setAnimal(animalDTO);

        if (ligne.getLigneLigneStatistiques() != null) {
            dto.setSousLignes(ligne.getLigneLigneStatistiques().stream()
                    .map(StatistiqueMapper::toLigneLigneStatistiqueDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }

    public static LigneLigneStatistiqueDTO toLigneLigneStatistiqueDTO(LigneLigneStatistique ligne) {
        LigneLigneStatistiqueDTO dto = new LigneLigneStatistiqueDTO();
        dto.setIdLigneLigneStat(ligne.getId_ligne_lignestat());
        dto.setQuantitecalculer(ligne.getQuantitecalculer());
        dto.setQuantitevalider(ligne.getQuantitevalider());
        dto.setAlimentId(ligne.getAlimentId());
        return dto;
    }
}
