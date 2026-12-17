package com.mmorenilladev.taskmanager.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mmorenilladev.taskmanager.dtos.request.CategoryRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.CategoryResponseDTO;
import com.mmorenilladev.taskmanager.exceptions.ErrorResponse;
import com.mmorenilladev.taskmanager.services.CategoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

/**
 * Controlador para la gestión de categorías.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v1/categories")
@Tag(name = "Categorías", description = "Operaciones relacionadas con la gestión de categorías")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    /**
     * Obtiene todas las categorías.
     *
     * @return ResponseEntity con la lista de categorías.
     */
    @Operation(summary = "Obtener todas las categorías", description = "Devuelve una lista con todas las categorías existentes.")
    @ApiResponse(responseCode = "200", description = "Categorías obtenidas correctamente")
    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
        List<CategoryResponseDTO> categories = categoryService.findAll();
        return ResponseEntity.ok(categories);
    }

    /**
     * Obtiene una categoría por su ID.
     *
     * @param id El ID de la categoría a obtener.
     * @return ResponseEntity con la categoría encontrada o un error 404 si no se
     *         encuentra.
     */
    @Operation(summary = "Obtener una categoría por su ID", description = "Devuelve la categoría correspondiente al ID proporcionado.")
    @ApiResponse(responseCode = "200", description = "Categoría encontrada correctamente")
    @ApiResponse(responseCode = "404", description = "Categoría no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "400", description = "Datos de la categoría inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> getCategoryById(@PathVariable Long id) {
        CategoryResponseDTO category = categoryService.findById(id);
        return ResponseEntity.ok(category);
    }

    /**
     * Crea una nueva categoría.
     *
     * @param category The category to create.
     * @return ResponseEntity con la categoría creada.
     */
    @Operation(summary = "Crear una nueva categoría", description = "Crea una nueva categoría con los datos proporcionados.", requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "DTO con los datos de la nueva categoría", required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryRequestDTO.class))))
    @ApiResponse(responseCode = "201", description = "Categoría creada correctamente")
    @ApiResponse(responseCode = "400", description = "Datos de la categoría inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping
    public ResponseEntity<CategoryResponseDTO> createCategory(@RequestBody CategoryRequestDTO category) {
        CategoryResponseDTO createdCategory = categoryService.create(category);
        return ResponseEntity.created(URI.create("/api/v1/categories/" + createdCategory.getId()))
                .body(createdCategory);
    }

    /**
     * Actualiza una categoría existente.
     *
     * @param id       El ID de la categoría a actualizar.
     * @param category The updated category.
     * @return ResponseEntity con la categoría actualizada o un error 404 si no se
     *         encuentra.
     */
    @Operation(summary = "Actualizar una categoría existente", description = "Actualiza los datos de una categoría existente.", requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "DTO con los datos actualizados de la categoría", required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = CategoryRequestDTO.class))))
    @ApiResponse(responseCode = "200", description = "Categoría actualizada correctamente")
    @ApiResponse(responseCode = "400", description = "Datos de la categoría inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> updateCategory(@PathVariable Long id,
            @RequestBody CategoryRequestDTO category) {
        CategoryResponseDTO updatedCategory = categoryService.update(id, category);
        return ResponseEntity.ok(updatedCategory);
    }

    /**
     * Elimina una categoría existente.
     *
     * @param id El ID de la categoría a eliminar.
     * @return ResponseEntity con un código de estado 204 si se elimina
     *         correctamente o un error 404 si no se encuentra.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una categoría existente", description = "Elimina una categoría existente por su ID.")
    @ApiResponse(responseCode = "204", description = "Categoría eliminada correctamente")
    @ApiResponse(responseCode = "404", description = "Categoría no encontrada")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}