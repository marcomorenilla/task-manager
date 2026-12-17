package com.mmorenilladev.taskmanager.validation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.mmorenilladev.taskmanager.utils.TaskUtils;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;


/**
 * Anotación que se utiliza para validar que las tareas con prioridad HIGH
 * tengan una fecha límite futura.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Documented
@Constraint(validatedBy = RequiereFechaLimiteValidator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface RequiereFechaLimite {

    String message() default TaskUtils.DATE_VALIDATION_MESSAGE;

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
