package com.statistique_service.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.statistique_service.dto.AlimentDTO;
import com.statistique_service.dto.AnimalDTO;

@FeignClient(name = "alimentation-service")
public interface AlimentationClient {
    
    @GetMapping("/api/animaux/{id}")
    AnimalDTO getAnimalById(@PathVariable("id") int id);

    @GetMapping("/api/aliments/{id}")
    AlimentDTO getAlimentById(@PathVariable("id") int id);
}
