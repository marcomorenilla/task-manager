package com.mmorenilladev.taskmanager.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mmorenilladev.taskmanager.dtos.request.LoginRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.LoginResponseDTO;
import com.mmorenilladev.taskmanager.services.AuthService;

/**
 * 
 * AuthController
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Método para iniciar sesión
     * 
     * @param loginRequest
     * @return
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    /**
     * Método para registrar un nuevo usuario
     * 
     * @param loginRequest
     * @return
     */
    @PostMapping("/register")
    public ResponseEntity<LoginResponseDTO> register(@RequestBody LoginRequestDTO loginRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(loginRequest));
    }
}
