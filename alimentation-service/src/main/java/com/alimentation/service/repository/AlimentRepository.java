package com.alimentation.service.repository;
import org.springframework.stereotype.Repository;

import com.alimentation.service.entity.Aliment;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface AlimentRepository extends JpaRepository<Aliment, Integer> {
}