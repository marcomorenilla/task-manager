package com.mmorenilladev.taskmanager.mappers;

import com.mmorenilladev.taskmanager.dtos.request.CategoryRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.CategoryResponseDTO;
import com.mmorenilladev.taskmanager.models.Category;

/**
 * Mapper para la entidad Category.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public class CategoryMapper {

    /**
     * Convierte un DTO de solicitud de categoría a la entidad de categoría.
     *
     * @param category el DTO de solicitud de categoría
     * @return la entidad de categoría
     */
    public static Category toEntity(CategoryRequestDTO category) {
        Category categoryEntity = new Category();
        categoryEntity.setName(category.getName());
        categoryEntity.setDescription(category.getDescription());
        return categoryEntity;
    }

    /**
     * Convierte una entidad de categoría a un DTO de respuesta de categoría.
     *
     * @param category la entidad de categoría
     * @return el DTO de respuesta de categoría
     */
    public static CategoryResponseDTO toResponse(Category category) {
        return CategoryResponseDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }

    private CategoryMapper() {
    }
}
