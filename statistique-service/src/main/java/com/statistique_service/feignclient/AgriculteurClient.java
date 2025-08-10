package com.statistique_service.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.statistique_service.dto.AgriculteurDTO;

@FeignClient(name = "agriculteur-service")
public interface AgriculteurClient {
    @GetMapping("/api/agriculteurs/{id}")
    AgriculteurDTO getAgriculteurById(@PathVariable("id") int id);
}
