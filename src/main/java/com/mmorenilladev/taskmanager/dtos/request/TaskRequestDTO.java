package com.mmorenilladev.taskmanager.dtos.request;

import java.time.LocalDate;
import java.util.List;

import com.mmorenilladev.taskmanager.models.TaskPriority;
import com.mmorenilladev.taskmanager.models.TaskStatus;
import com.mmorenilladev.taskmanager.utils.TaskUtils;
import com.mmorenilladev.taskmanager.validation.RequiereFechaLimite;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la solicitud de creación de una tarea.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@RequiereFechaLimite
@Schema(description = "DTO para la solicitud de creación de una tarea")
public class TaskRequestDTO {
    @NotBlank(message = TaskUtils.TASK_TITLE_NOT_BLANK_MESSAGE)
    @Size(max = 150)
    private String title;
    @Size(max = 150, message = TaskUtils.TASK_DESCRIPTION_SIZE_MESSAGE)
    private String description;

    @NotNull(message = TaskUtils.TASK_STATUS_NOT_NULL_MESSAGE)
    @Schema(description = "Estado de la tarea", example = "PENDING, IN_PROGRESS, DONE")
    private TaskStatus status;

    @NotNull(message = TaskUtils.TASK_PRIORITY_NOT_NULL_MESSAGE)
    @Schema(description = "Prioridad de la tarea", example = "LOW, MEDIUM, HIGH")
    private TaskPriority priority;

    @Future(message = TaskUtils.TASK_DUE_DATE_FUTURE_MESSAGE)
    private LocalDate dueDate;
    private Long categoryId;

    @Schema(description = "IDs de las etiquetas de la tarea")
    private List<Long> tagIds;

    /**
     * Constructor para crear un DTO de solicitud de tarea.
     * 
     * @param title    El título de la tarea.
     * @param status   El estado de la tarea.
     * @param priority La prioridad de la tarea.
     */
    public TaskRequestDTO(String title, TaskStatus status, TaskPriority priority) {
        this.title = title;
        this.status = status;
        this.priority = priority;
    }

}
