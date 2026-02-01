package com.example.Authentication.security.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Authentication.persistance.model.User;
import com.example.Authentication.security.controller.converter.UserConverter;
import com.example.Authentication.security.controller.dto.AuthResponseDTO;
import com.example.Authentication.security.controller.dto.LoginRequestDTO;
import com.example.Authentication.security.controller.dto.RefreshRequestDTO;
import com.example.Authentication.security.controller.dto.RegisterRequestDTO;
import com.example.Authentication.security.controller.dto.UserDTO;
import com.example.Authentication.security.service.AuthService;

import lombok.AllArgsConstructor;

@Controller
@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    UserConverter userConverter ;

    AuthService authService;
    
    @PostMapping(value = "/register")
    public ResponseEntity<UserDTO> register(@RequestBody RegisterRequestDTO registerRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userConverter.toDto(authService.register(userConverter.registerToEntity(registerRequestDTO))));
    }

    @PostMapping(value = "/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequestDTO request) {
        return ResponseEntity.ok(authService.login(userConverter.loginToEntity(request)));
    }

    @GetMapping(value="/me")
    public UserDTO me(@AuthenticationPrincipal User userLogueado) {
        return userConverter.toDto(userLogueado);
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponseDTO> refreshToken(@RequestBody RefreshRequestDTO request) {
        // Devuelve 200 OK con el nuevo par de tokens
        return ResponseEntity.ok(authService.refreshToken(request.getRefreshToken()));
    }
    

}
