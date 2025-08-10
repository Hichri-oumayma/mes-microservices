package com.alimentation.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alimentation.service.entity.Animal;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Integer> {
}