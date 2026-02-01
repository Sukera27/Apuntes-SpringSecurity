package com.example.Authentication.persistance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Authentication.persistance.model.Rol;

public interface RolRepository extends JpaRepository<Rol, Object> {
    Optional<Rol> findByRolName(String rolName);
}
