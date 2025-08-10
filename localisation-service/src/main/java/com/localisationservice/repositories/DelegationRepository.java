package com.localisationservice.repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import com.localisationservice.entity.Delegation;

public interface DelegationRepository extends JpaRepository<Delegation, Integer> {}


