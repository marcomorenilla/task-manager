package com.mmorenilladev.taskmanager.services;

import java.util.List;

import com.mmorenilladev.taskmanager.dtos.request.CategoryRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.CategoryResponseDTO;

/**
 * Servicio para la entidad Category.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public interface CategoryService {

    /**
     * Devuelve una lista con todas las categorías.
     *
     * @return Lista de categorías.
     */
    List<CategoryResponseDTO> findAll();

    /**
     * Devuelve una categoría por su ID.
     *
     * @param id ID de la categoría.
     * @return Categoría encontrada.
     * @throws CategoryNotFoundException Si la categoría no se encuentra.
     */
    CategoryResponseDTO findById(Long id);

    /**
     * Crea una nueva categoría.
     *
     * @param categoryRequestDTO Datos de la categoría a crear.
     * @return Categoría creada.
     */
    CategoryResponseDTO create(CategoryRequestDTO categoryRequestDTO);

    /**
     * Actualiza una categoría existente.
     *
     * @param id                 ID de la categoría a actualizar.
     * @param categoryRequestDTO Datos de la categoría a actualizar.
     * @return Categoría actualizada.
     * @throws CategoryNotFoundException Si la categoría no se encuentra.
     */
    CategoryResponseDTO update(Long id, CategoryRequestDTO categoryRequestDTO);

    /**
     * Elimina una categoría por su ID.
     *
     * @param id ID de la categoría a eliminar.
     * @return Categoría eliminada.
     * @throws CategoryNotFoundException Si la categoría no se encuentra.
     */
    CategoryResponseDTO delete(Long id);

}
