package com.mmorenilladev.taskmanager.services;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mmorenilladev.taskmanager.dtos.request.LoginRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.LoginResponseDTO;
import com.mmorenilladev.taskmanager.exceptions.UserAlreadyRegisteredException;
import com.mmorenilladev.taskmanager.models.AppUser;
import com.mmorenilladev.taskmanager.models.Role;
import com.mmorenilladev.taskmanager.repositories.AppUserRepository;
import com.mmorenilladev.taskmanager.security.JwtService;
import com.mmorenilladev.taskmanager.utils.TaskUtils;

/**
 * Servicio de autenticación
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Service
public class AuthService {

    private AuthenticationManager authenticationManager;
    private PasswordEncoder passwordEncoder;
    private AppUserRepository userRepository;
    private JwtService jwtService;

    /**
     * Constructor de la clase AuthService
     * 
     * @param authenticationManager Proveedor de autenticación
     * @param passwordEncoder       Codificador de contraseñas
     * @param userRepository        Repositorio de usuarios
     * @param jwtService            Servicio de JWT
     */
    public AuthService(AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder,
            AppUserRepository userRepository, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    /**
     * Realiza el login de un usuario y genera un token JWT
     * 
     * @param login Objeto con los datos de login
     * @return Token JWT
     */
    public LoginResponseDTO login(LoginRequestDTO login) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(login.getUsername(), login.getPassword()));
        AppUser user = userRepository.findByUsername(login.getUsername()).orElseThrow();
        return new LoginResponseDTO(jwtService.generateToken(user));
    }

    /**
     * Registra un nuevo usuario
     * 
     * @param register Objeto con los datos de registro
     * @return Token JWT
     */
    public LoginResponseDTO register(LoginRequestDTO register) {
        if (userRepository.findByUsername(register.getUsername()).isPresent()) {
            throw new UserAlreadyRegisteredException(TaskUtils.USER_ALREADY_EXISTS);
        }
        AppUser user = new AppUser(register.getUsername(), passwordEncoder.encode(register.getPassword()), Role.USER);
        userRepository.save(user);
        return new LoginResponseDTO(jwtService.generateToken(user));
    }
}
