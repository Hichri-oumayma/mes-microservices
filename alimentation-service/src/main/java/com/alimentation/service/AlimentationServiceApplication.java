package com.alimentation.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.FeignClient;
@EnableDiscoveryClient
@SpringBootApplication
@FeignClient
class AlimentationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AlimentationServiceApplication.class, args);
	}

}
