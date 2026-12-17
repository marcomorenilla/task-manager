package com.mmorenilladev.taskmanager.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mmorenilladev.taskmanager.models.Category;

/**
 * Repositorio para la entidad Category.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {

}
