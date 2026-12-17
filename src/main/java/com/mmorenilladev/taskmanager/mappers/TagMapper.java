package com.mmorenilladev.taskmanager.mappers;

import com.mmorenilladev.taskmanager.dtos.request.TagRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.TagResponseDTO;
import com.mmorenilladev.taskmanager.models.Tag;

/**
 * Mapper para la entidad Tag.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */

public class TagMapper {

    /**
     * Convierte un TagRequestDTO en una entidad Tag.
     *
     * @param tag El DTO de la etiqueta.
     * @return La entidad Tag.
     */
    public static Tag toEntity(TagRequestDTO tag) {
        Tag entity = new Tag();
        entity.setName(tag.getName());
        return entity;
    }

    /**
     * Convierte una entidad Tag en un TagResponseDTO.
     *
     * @param tag La entidad de la etiqueta.
     * @return El DTO de la etiqueta.
     */
    public static TagResponseDTO toResponse(Tag tag) {
        return TagResponseDTO.builder()
                .id(tag.getId())
                .name(tag.getName())
                .build();
    }

    private TagMapper() {
    }
}
