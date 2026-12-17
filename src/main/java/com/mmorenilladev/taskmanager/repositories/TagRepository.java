package com.mmorenilladev.taskmanager.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mmorenilladev.taskmanager.models.Tag;

/**
 * Interfaz del repositorio de etiquetas.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */

public interface TagRepository extends JpaRepository<Tag, Long> {

}
