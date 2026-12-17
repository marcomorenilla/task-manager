package com.mmorenilladev.taskmanager.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mmorenilladev.taskmanager.models.AppUser;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    /**
     * Busca un usuario por su nombre de usuario
     * 
     * @param username
     * @return el usuario encontrado, o Optional.empty() si no se encuentra
     */
    Optional<AppUser> findByUsername(String username);

    /**
     * Verifica si existe un usuario con el nombre de usuario especificado
     * 
     * @param username
     * @return true si existe un usuario con ese nombre de usuario, false en caso
     *         contrario
     */
    boolean existsByUsername(String username);

}
