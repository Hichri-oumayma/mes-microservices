package com.utilisateurservice.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.utilisateurservice.entity.User;

public interface UserRepository extends JpaRepository<User, String> {
    boolean existsByEmail(String email);
}
