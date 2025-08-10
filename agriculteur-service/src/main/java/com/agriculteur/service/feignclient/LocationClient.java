package com.agriculteur.service.feignclient;

import com.agriculteur.service.DTO.DelegationDTO;
import com.agriculteur.service.DTO.GouvernoratDTO;
import com.agriculteur.service.DTO.IdRequest;
import com.agriculteur.service.DTO.ImadaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
@FeignClient(name = "location-service")
public interface LocationClient {

    @GetMapping("/api/gouvernorats/{id}")
    GouvernoratDTO getGouvernorat(@PathVariable("id") int id);

    @GetMapping("/api/delegations/{id}")
    DelegationDTO getDelegation(@PathVariable("id") int id);

    @GetMapping("/api/imadas/{id}")
    ImadaDTO getImada(@PathVariable("id") int id);

    
}
