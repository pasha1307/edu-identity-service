package com.example.identityservice.repository;

import com.example.identityservice.model.Identity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdentityRepository extends JpaRepository<Identity, String> {

    boolean existsByEmail(String email);
}
