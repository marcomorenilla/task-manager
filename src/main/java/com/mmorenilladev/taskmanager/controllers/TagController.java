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

import com.mmorenilladev.taskmanager.dtos.request.TagRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.TagResponseDTO;
import com.mmorenilladev.taskmanager.services.TagService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

/**
 * Controlador para la gestión de etiquetas.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@RestController
@RequestMapping("api/v1/tags")
@Tag(name = "Etiquetas", description = "Operaciones relacionadas con la gestión de etiquetas")
public class TagController {

    private final TagService tagService;

    /**
     * Constructor de la clase.
     * 
     * @param tagService Servicio de etiquetas.
     */
    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    /**
     * Obtiene todas las etiquetas.
     * 
     * @return ResponseEntity con la lista de etiquetas.
     */
    @Operation(summary = "Obtener todas las etiquetas", description = "Devuelve una lista con todas las etiquetas existentes.")
    @ApiResponse(responseCode = "200", description = "Etiquetas encontradas correctamente")
    @ApiResponse(responseCode = "400", description = "Etiquetas no encontradas")
    @GetMapping
    public ResponseEntity<List<TagResponseDTO>> getAllTags() {
        List<TagResponseDTO> tags = tagService.findAll();
        return ResponseEntity.ok(tags);
    }

    /**
     * Obtiene una etiqueta por su ID.
     * 
     * @param id ID de la etiqueta.
     * @return ResponseEntity con la etiqueta encontrada o 404 si no se encuentra.
     */
    @Operation(summary = "Obtener una etiqueta por su ID", description = "Devuelve la etiqueta correspondiente al ID proporcionado.")
    @ApiResponse(responseCode = "200", description = "Etiqueta encontrada correctamente")
    @ApiResponse(responseCode = "400", description = "ID de la etiqueta inválido")
    @ApiResponse(responseCode = "404", description = "Etiqueta no encontrada")
    @GetMapping("/{id}")
    public ResponseEntity<TagResponseDTO> getTagById(@PathVariable Long id) {
        TagResponseDTO tag = tagService.findById(id);
        return ResponseEntity.ok(tag);
    }

    /**
     * Crea una nueva etiqueta.
     * 
     * @param tagRequestDTO DTO con los datos de la nueva etiqueta.
     * @return ResponseEntity con la etiqueta creada.
     */
    @Operation(summary = "Crear una nueva etiqueta", description = "Crea una nueva etiqueta con los datos proporcionados.", requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "DTO con los datos de la nueva etiqueta", required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = TagRequestDTO.class))))
    @ApiResponse(responseCode = "201", description = "Etiqueta creada correctamente")
    @ApiResponse(responseCode = "400", description = "Solicitud incorrecta")
    @PostMapping
    public ResponseEntity<TagResponseDTO> createTag(@RequestBody TagRequestDTO tagRequestDTO) {
        TagResponseDTO createdTag = tagService.create(tagRequestDTO);
        return ResponseEntity.status(201).location(URI.create("/api/v1/tags" + createdTag.getId())).body(createdTag);
    }

    /**
     * Actualiza una etiqueta existente.
     * 
     * @param id            ID de la etiqueta a actualizar.
     * @param tagRequestDTO DTO con los datos actualizados de la etiqueta.
     * @return ResponseEntity con la etiqueta actualizada o 404 si no se encuentra.
     */
    @Operation(summary = "Actualizar una etiqueta existente", description = "Actualiza los datos de una etiqueta existente.", requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "DTO con los datos actualizados de la etiqueta", required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = TagRequestDTO.class))))
    @ApiResponse(responseCode = "200", description = "Etiqueta actualizada correctamente")
    @ApiResponse(responseCode = "404", description = "Etiqueta no encontrada")
    @ApiResponse(responseCode = "400", description = "Solicitud incorrecta")
    @PutMapping("/{id}")
    public ResponseEntity<TagResponseDTO> updateTag(@PathVariable Long id, @RequestBody TagRequestDTO tagRequestDTO) {
        TagResponseDTO updatedTag = tagService.update(id, tagRequestDTO);
        return ResponseEntity.ok(updatedTag);
    }

    /**
     * Elimina una etiqueta por su ID.
     * 
     * @param id ID de la etiqueta a eliminar.
     * @return ResponseEntity con el resultado de la operación.
     */
    @Operation(summary = "Eliminar una etiqueta", description = "Elimina una etiqueta por su ID.")
    @ApiResponse(responseCode = "204", description = "Etiqueta eliminada correctamente")
    @ApiResponse(responseCode = "404", description = "Etiqueta no encontrada")
    @ApiResponse(responseCode = "400", description = "Solicitud incorrecta")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable Long id) {
        tagService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
