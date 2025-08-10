package com.distributor.service.feignclient;

import com.distributor.service.DTO.DelegationDTO;
import com.distributor.service.DTO.GouvernoratDTO;
import com.distributor.service.DTO.ImadaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
@FeignClient(name = "location-service")
public interface LocationClient {

    @GetMapping("/api/gouvernorats/{id}")
    GouvernoratDTO getGouvernorat(@PathVariable("id") int id);

    @GetMapping("/api/delegations/{id}")
    DelegationDTO getDelegation(@PathVariable("id") int id);

    @GetMapping("/api/imadas/{id}")
    ImadaDTO getImada(@PathVariable("id") int id);

    @PostMapping("/api/gouvernorats")
    GouvernoratDTO saveGouvernorat(@RequestBody GouvernoratDTO gouvernorat);

    @PostMapping("/api/delegations")
    DelegationDTO saveDelegation(@RequestBody DelegationDTO delegation);

    @PostMapping("/api/imadas")
    ImadaDTO saveImada(@RequestBody ImadaDTO imada);
}
