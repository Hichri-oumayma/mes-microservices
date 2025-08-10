package com.agriculteur.service.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.agriculteur.service.DTO.DistributeurDTO;



@FeignClient(name = "distributor-service")
public interface DistributeurClient {

    @GetMapping("/api/distributeurs/{id}")
    DistributeurDTO getDistributeur(@PathVariable Integer id);

}
