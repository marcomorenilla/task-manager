package com.mmorenilladev.taskmanager.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.mmorenilladev.taskmanager.repositories.AppUserRepository;
import com.mmorenilladev.taskmanager.utils.TaskUtils;

/**
 * 
 * AppConfig configuración de aplicación
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Configuration
public class AppConfig {
    /**
     * Crea un servicio de detalles de usuario
     * 
     * @param userRepository Repositorio de usuarios
     * @return Servicio de detalles de usuario
     */
    @Bean
    public UserDetailsService userDetailsService(AppUserRepository userRepository) {
        return userName -> userRepository.findByUsername(userName)
                .orElseThrow(() -> new UsernameNotFoundException(TaskUtils.USER_NOT_FOUND));
    }

    /**
     * Crea un codificador de contraseñas
     * 
     * @return Codificador de contraseñas
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Crea un gestor de autenticación
     * 
     * @param config Configuración de autenticación
     * @return Gestor de autenticación
     * @throws Exception Si ocurre un error al crear el gestor de autenticación
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

}
