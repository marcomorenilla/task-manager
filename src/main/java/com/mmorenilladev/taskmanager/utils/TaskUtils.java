package com.mmorenilladev.taskmanager.utils;

/**
 * 
 * Clase de constantes para Tareas
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public class TaskUtils {

    private TaskUtils() {
        // Constructor privado para evitar instanciación
    }

    // Tamaño máximo de página
    public static final int PAGE_MAX_SIZE = 100;

    // Mensajes de excepciones en clases
    public static final String TASK_NOT_FOUND_MESSAGE = "La tarea con el id {0} no fue encontrada";
    public static final String TASK_ILLEGAL_ARGUMENT_MESSAGE = "El parámetro recibido no es válido";
    public static final String TASK_OVERSIZE_MESSAGE = "El tamaño de la página excede el límite permitido";
    public static final String CATEGORY_NOT_FOUND_MESSAGE = "Categoría no encontrada con id: ";
    public static final String TAG_NOT_FOUND_MESSAGE = "Tag no encontrado con id: ";
    public static final String AUTH_ERROR_MESSAGE = "Usuario o contraseña incorrectos";
    public static final String USER_NOT_FOUND = "Usuario no encontrado";
    public static final String USER_ALREADY_EXISTS = "El usuario ya existe";

    // Excepciones generadas por Spring
    public static final String RESOURCE_NOT_FOUND_MESSAGE = "La ruta no existe: {0}";

    // Mensajes en campos de validación
    public static final String DATE_VALIDATION_MESSAGE = "Si la prioridad es HIGH debe venir con fecha requerida";
    public static final String TASK_TITLE_NOT_BLANK_MESSAGE = "El título de la tarea es obligatorio";
    public static final String TASK_DESCRIPTION_SIZE_MESSAGE = "La descripción de la tarea no puede exceder 150 caracteres";
    public static final String TASK_STATUS_NOT_NULL_MESSAGE = "El estado de la tarea es obligatorio";
    public static final String TASK_PRIORITY_NOT_NULL_MESSAGE = "La prioridad de la tarea es obligatoria";
    public static final String TASK_DUE_DATE_FUTURE_MESSAGE = "La fecha límite debe ser futura";
    public static final String VALIDATION_GENERIC_ERROR = "Error de validación";

    // Mensajes filtros autenticación
    public static final String AUTH_401_BODY_MESSAGE = "Necesitas estar autenticado para acceder a los recursos";
    public static final String AUTH_403_BODY_MESSAGE = "No tienes permisos para acceder a los recursos";
    public static final String AUTH_403_ERROR_MESSAGE = "Acceso denegado";

}
