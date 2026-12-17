package com.mmorenilladev.taskmanager.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.mmorenilladev.taskmanager.dtos.request.CategoryRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.CategoryResponseDTO;
import com.mmorenilladev.taskmanager.mappers.CategoryMapper;
import com.mmorenilladev.taskmanager.models.Category;
import com.mmorenilladev.taskmanager.repositories.CategoryRepository;
import com.mmorenilladev.taskmanager.services.CategoryService;
import com.mmorenilladev.taskmanager.utils.TaskUtils;

/**
 * Implementación del servicio para la entidad Category.
 *
 * @author Marco Antonio Morenilla
 * @version 1.0
 */

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    /**
     * Constructor de la clase CategoryServiceImpl.
     *
     * @param categoryRepository el repositorio de categorías
     */
    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    /**
     * Implementación de CategoryService
     * 
     * {@inheritDoc}
     */
    @Override
    public List<CategoryResponseDTO> findAll() {
        List<Category> categories = categoryRepository.findAll();
        List<CategoryResponseDTO> response = new ArrayList<>();
        for (Category category : categories) {
            response.add(CategoryMapper.toResponse(category));
        }
        return response;
    }

    /**
     * Implementación de CategoryService
     * 
     * {@inheritDoc}
     */
    @Override
    public CategoryResponseDTO findById(Long id) {
        Optional<Category> category = categoryRepository.findById(id);
        if (category.isPresent()) {
            return CategoryMapper.toResponse(category.get());
        } else {
            throw new NoSuchElementException(TaskUtils.CATEGORY_NOT_FOUND_MESSAGE + id);
        }
    }

    /**
     * Implementación de CategoryService
     * 
     * {@inheritDoc}
     */
    @Override
    public CategoryResponseDTO create(CategoryRequestDTO categoryRequestDTO) {
        Category category = CategoryMapper.toEntity(categoryRequestDTO);
        category = categoryRepository.save(category);
        return CategoryMapper.toResponse(category);
    }

    /**
     * Implementación de CategoryService
     * 
     * {@inheritDoc}
     */
    @Override
    public CategoryResponseDTO update(Long id, CategoryRequestDTO categoryRequestDTO) {
        Optional<Category> existingCategory = categoryRepository.findById(id);
        if (!existingCategory.isPresent()) {
            throw new NoSuchElementException(TaskUtils.CATEGORY_NOT_FOUND_MESSAGE + id);
        } else {
            Category category = existingCategory.get();
            category.setName(categoryRequestDTO.getName());
            category.setDescription(categoryRequestDTO.getDescription());
            category = categoryRepository.save(category);
            return CategoryMapper.toResponse(category);
        }
    }

    /**
     * Implementación de CategoryService
     * 
     * {@inheritDoc}
     */
    @Override
    public CategoryResponseDTO delete(Long id) {
        Optional<Category> existingCategory = categoryRepository.findById(id);
        if (!existingCategory.isPresent()) {
            throw new NoSuchElementException(TaskUtils.CATEGORY_NOT_FOUND_MESSAGE + id);
        } else {
            Category category = existingCategory.get();
            categoryRepository.delete(category);
            return CategoryMapper.toResponse(category);
        }
    }
}