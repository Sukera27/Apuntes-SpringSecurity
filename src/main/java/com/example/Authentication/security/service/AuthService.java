package com.example.Authentication.security.service;

import java.time.LocalDate;
import java.util.NoSuchElementException;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Authentication.persistance.model.Rol;
import com.example.Authentication.persistance.model.User;
import com.example.Authentication.persistance.repository.RolRepository;
import com.example.Authentication.persistance.repository.UserRepository;
import com.example.Authentication.security.controller.dto.AuthResponseDTO;

import io.jsonwebtoken.JwtException;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final RolRepository rolRepository;

    private final JwtServiceImpl jwtService;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager autenticacionManager;

    private final UserDetailsService userDetailsService;

    public AuthResponseDTO login(User user){
        
        autenticacionManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));

        User userEntity = userRepository.findByUsername(user.getUsername()).orElseThrow(
            () -> new NoSuchElementException("User not found")
        );

        String token = jwtService.generateAccessToken(userEntity);



        return new AuthResponseDTO(token, jwtService.getAccessTokenExpiresIn(), jwtService.generateRefreshToken(user), null);

    }

    public User register(User user){

        Rol rol = rolRepository.findByRolName("USER").orElseThrow(()->new NoSuchElementException("Rol not found"));

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setCreateDate(LocalDate.now());
        user.setUserRol(rol);

        return userRepository.save(user);
    }

    public AuthResponseDTO refreshToken(String refreshToken){
        
        final String username;
        try {
            username = jwtService.getUsernameFromAccessToken(refreshToken);
        } catch (JwtException e) {
            throw new IllegalArgumentException("Refresh Token inválido: " + e.getMessage());
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(username);

        if(!jwtService.isRefreshTokenValid(username, userDetails)){
            throw new IllegalArgumentException("Refresh Token expirado o no válido para el usuario.");
        }
        

        User userEntity = (User) userDetails;

        String newAccessToken = jwtService.generateAccessToken(userEntity);


        return AuthResponseDTO.builder().accessToken(newAccessToken).expiresIn(jwtService.getAccessTokenExpiresIn()).refreshToken(refreshToken).build();
    }

}
