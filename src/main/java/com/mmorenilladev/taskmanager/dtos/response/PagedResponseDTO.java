package com.mmorenilladev.taskmanager.dtos.response;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la respuesta paginada.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

@Schema(description = "DTO para la respuesta paginada")
public class PagedResponseDTO<T> {
    @Schema(description = "Lista de contenido", example = "[{\"id\": 1, \"name\": \"Category 1\"}, {\"id\": 2, \"name\": \"Category 2\"}]")
    private List<T> content;
    @Schema(description = "Número de página", example = "1")
    private int pageNumber;
    @Schema(description = "Tamaño de la página", example = "10")
    private int pageSize;
    @Schema(description = "Total de páginas", example = "5")
    private int totalPages;
    @Schema(description = "Si es la última página", example = "false")
    private boolean last;

}
