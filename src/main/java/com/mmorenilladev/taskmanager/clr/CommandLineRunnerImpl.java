package com.mmorenilladev.taskmanager.clr;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.mmorenilladev.taskmanager.models.AppUser;
import com.mmorenilladev.taskmanager.models.Role;
import com.mmorenilladev.taskmanager.repositories.AppUserRepository;

/**
 * Implementación de CommandLineRunner para inicializar datos de prueba
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Component
public class CommandLineRunnerImpl implements CommandLineRunner {

    @Value("${admin.username}")
    private String adminUserName;
    @Value("${admin.password}")
    private String adminPassword;

    private final AppUserRepository userRepository;
    private final PasswordEncoder encoder;

    /**
     * Constructor de la clase CommandLineRunnerImpl
     * 
     * @param userRepository
     * @param encoder
     */
    public CommandLineRunnerImpl(AppUserRepository userRepository, PasswordEncoder encoder) {
        this.userRepository = userRepository;
        this.encoder = encoder;
    }

    /**
     * Ejecuta el código de inicialización.
     * 
     * {@inheritDoc}
     */
    @Override
    public void run(String... args) throws Exception {
        AppUser user = new AppUser(adminUserName, encoder.encode(adminPassword), Role.ADMIN);
        if (!userRepository.existsByUsername(user.getUsername())) {
            userRepository.save(user);
        }
    }

}
