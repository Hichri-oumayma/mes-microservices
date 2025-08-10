package com.distributor.service.repository;

import com.distributor.service.entity.Distributeur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DistributeurRepository extends JpaRepository<Distributeur, Integer> {
}
