package com.mmorenilladev.taskmanager.dtos.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la entidad Tag.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO para la entidad Tag")
public class TagRequestDTO {
    @Schema(description = "Nombre de la etiqueta", example = "Backend")
    private String name;
}
