package com.mmorenilladev.taskmanager.validation;

import java.time.ZoneId;

import com.mmorenilladev.taskmanager.dtos.request.TaskRequestDTO;
import com.mmorenilladev.taskmanager.models.TaskPriority;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


/**
 * Validador que asegura que las tareas con prioridad HIGH tengan una fecha
 * límite futura.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public class RequiereFechaLimiteValidator implements ConstraintValidator<RequiereFechaLimite, TaskRequestDTO> {

    /**
     * Implementación de la validación para tareas.
     * {@inheritDoc}
     */

    @Override
    public boolean isValid(TaskRequestDTO task, ConstraintValidatorContext context) {
        if (task.getPriority() == TaskPriority.HIGH) {
            return task.getDueDate() != null
                    && task.getDueDate().isAfter(java.time.LocalDate.now(ZoneId.systemDefault()));
        }
        return true;
    }
}
