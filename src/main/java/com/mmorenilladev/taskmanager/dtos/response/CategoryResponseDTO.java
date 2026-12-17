package com.mmorenilladev.taskmanager.dtos.response;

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
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

@Schema(description = "DTO para la entidad Category")
public class CategoryResponseDTO {

    private Long id;
    private String name;
    private String description;

}
