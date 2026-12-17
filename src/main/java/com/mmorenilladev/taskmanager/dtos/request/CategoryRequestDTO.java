package com.mmorenilladev.taskmanager.dtos.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la entidad Category.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 * @since 1.0
 */
@Schema(description = "DTO para la entidad Category")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryRequestDTO {
    @Schema(description = "Nombre de la categoría", example = "Backend")
    private String name;
    @Schema(description = "Descripción de la categoría", example = "Categoría para tareas relacionadas con el Backend")
    private String description;

}
