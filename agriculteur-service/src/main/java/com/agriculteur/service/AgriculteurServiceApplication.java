package com.agriculteur.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient         // Pour l'enregistrement auprès d’Eureka
@EnableFeignClients            // Pour activer les clients Feign
public class AgriculteurServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AgriculteurServiceApplication.class, args);
	}

}
