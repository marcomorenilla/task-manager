package com.mmorenilladev.taskmanager.mappers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;

import com.mmorenilladev.taskmanager.dtos.request.TaskRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.PagedResponseDTO;
import com.mmorenilladev.taskmanager.dtos.response.TagResponseDTO;
import com.mmorenilladev.taskmanager.dtos.response.TaskResponseDTO;
import com.mmorenilladev.taskmanager.models.Tag;
import com.mmorenilladev.taskmanager.models.Task;

/**
 * Mapper para convertir objetos de tipo Task a DTOs y viceversa.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public class TaskMapper {

    /**
     * Convierte un objeto Task a un DTO de respuesta.
     * 
     * @param task El objeto Task a convertir.
     * @return El DTO de respuesta.
     */
    public static TaskResponseDTO toResponseDTO(Task task) {

        List<TagResponseDTO> tags = new ArrayList<>();

        if (task.getTags() != null) {
            for (Tag tag : task.getTags()) {
                tags.add(TagResponseDTO.builder()
                        .id(tag.getId())
                        .name(tag.getName())
                        .build());
            }
        }

        return TaskResponseDTO.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .dueDate(task.getDueDate())
                .createdAt(task.getCreatedAt())
                .categoryName(task.getCategory() != null ? task.getCategory().getName() : null)
                .tags(tags)
                .build();
    }

    /**
     * Convierte un DTO de solicitud a un objeto Task.
     * 
     * @param task El DTO de solicitud a convertir.
     * @return El objeto Task.
     */
    public static Task toEntity(TaskRequestDTO task) {
        Task entity = new Task();
        entity.setTitle(task.getTitle());
        entity.setDescription(task.getDescription());
        entity.setStatus(task.getStatus());
        entity.setPriority(task.getPriority());
        entity.setDueDate(task.getDueDate());
        return entity;
    }

    /**
     * Convierte una página de objetos Task a un DTO de respuesta paginada.
     * 
     * @param pagedResponse La página de objetos Task a convertir.
     * @return El DTO de respuesta paginada.
     */
    public static PagedResponseDTO<TaskResponseDTO> toPagedResponseDTO(Page<Task> pagedResponse) {
        List<TaskResponseDTO> content = new ArrayList<>();
        for (Task task : pagedResponse.getContent()) {
            content.add(toResponseDTO(task));
        }
        return PagedResponseDTO.<TaskResponseDTO>builder()
                .content(content)
                .pageNumber(pagedResponse.getNumber())
                .pageSize(pagedResponse.getSize())
                .totalPages(pagedResponse.getTotalPages())
                .last(!pagedResponse.hasNext())
                .build();
    }

}