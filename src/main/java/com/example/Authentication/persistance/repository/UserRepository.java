package com.example.Authentication.persistance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Authentication.persistance.model.User;

public interface UserRepository extends JpaRepository<User, Object>{
    Optional<User> findByUsername(String username);
}
