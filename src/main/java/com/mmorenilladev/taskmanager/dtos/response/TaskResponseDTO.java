package com.mmorenilladev.taskmanager.dtos.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.mmorenilladev.taskmanager.models.TaskPriority;
import com.mmorenilladev.taskmanager.models.TaskStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la respuesta de una tarea.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TaskResponseDTO {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDate dueDate;
    private LocalDateTime createdAt;

    private String categoryName;

    private List<TagResponseDTO> tags;
}
