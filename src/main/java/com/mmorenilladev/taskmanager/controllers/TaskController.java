package com.mmorenilladev.taskmanager.controllers;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mmorenilladev.taskmanager.dtos.request.TaskRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.PagedResponseDTO;
import com.mmorenilladev.taskmanager.dtos.response.TaskResponseDTO;
import com.mmorenilladev.taskmanager.exceptions.ErrorResponse;
import com.mmorenilladev.taskmanager.models.TaskPriority;
import com.mmorenilladev.taskmanager.models.TaskStatus;
import com.mmorenilladev.taskmanager.services.TaskService;

import jakarta.validation.Valid;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

/**
 * Controlador para gestionar las tareas.
 * TaskController
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@RestController
@RequestMapping("/api/v1/tasks")
@Tag(name = "Tareas", description = "Operaciones relacionadas con la gestión de tareas")
public class TaskController {

    private final TaskService taskService;

    /**
     * Constructor para inyección de dependencias
     * 
     * @param taskService
     */
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * Devuelve todas las tareas
     * 
     * @return ResponseEntity con la lista de tareas
     */
    @GetMapping("")
    @Operation(summary = "Obtener todas las tareas", description = "Devuelve una lista con todas las tareas existentes.")
    @ApiResponse(responseCode = "200", description = "Tareas obtenidas correctamente")
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "400", description = "Parámetros de consulta inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    public ResponseEntity<Object> getAlltasks(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "10") int size,
            @RequestParam(required = false, defaultValue = "createdAt,desc") String sort) {
        PagedResponseDTO<TaskResponseDTO> tasks = taskService.findAll(page, size, sort);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Devuelve una tarea por su ID
     * 
     * @param id El ID de la tarea
     * @return ResponseEntity con la tarea encontrada o 404 si no se encuentra
     */
    @Operation(summary = "Obtener una tarea por su ID", description = "Devuelve la tarea correspondiente al ID proporcionado.")
    @ApiResponse(responseCode = "200", description = "Tarea encontrada correctamente")
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "400", description = "Datos de la tarea inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id) {
        TaskResponseDTO task = taskService.findById(id);
        return ResponseEntity.ok(task);
    }

    /**
     * Devuelve las tareas por categoría
     * 
     * @param categoryId El ID de la categoría
     * @param page       La página a devolver
     * @param size       El tamaño de la página
     * @param sort       El campo por el que ordenar
     * @return ResponseEntity con la lista de tareas
     */
    @GetMapping("/by-category/{categoryId}")
    @Operation(summary = "Obtener tareas por categoría", description = "Devuelve la lista de tareas correspondientes a la categoría proporcionada.")
    @ApiResponse(responseCode = "200", description = "Tareas encontradas correctamente")
    @ApiResponse(responseCode = "400", description = "Datos de la tarea inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    public ResponseEntity<PagedResponseDTO<TaskResponseDTO>> getTasksByCategory(@PathVariable Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt,desc") String sort) {
        PagedResponseDTO<TaskResponseDTO> tasks = taskService.findByCategoryId(categoryId, page, size, sort);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Devuelve las tareas por etiqueta
     * 
     * @param tagId El ID de la etiqueta
     * @param page  La página a devolver
     * @param size  El tamaño de la página
     * @param sort  El campo por el que ordenar
     * @return ResponseEntity con la lista de tareas
     */
    @GetMapping("/by-tag/{tagId}")
    @Operation(summary = "Obtener tareas por etiqueta", description = "Devuelve la lista de tareas correspondientes a la etiqueta proporcionada.")
    @ApiResponse(responseCode = "200", description = "Tareas encontradas correctamente")
    @ApiResponse(responseCode = "400", description = "Datos de la tarea inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    public ResponseEntity<PagedResponseDTO<TaskResponseDTO>> getTasksByTag(@PathVariable Long tagId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt,desc") String sort) {
        PagedResponseDTO<TaskResponseDTO> tasks = taskService.findByTagId(tagId, page, size, sort);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Devuelve las tareas por estado y prioridad
     * 
     * @param status   El estado de la tarea
     * @param priority La prioridad de la tarea
     * @param page     La página a devolver
     * @param size     El tamaño de la página
     * @param sort     El campo por el que ordenar
     * @return ResponseEntity con la lista de tareas o 404 si no se encuentran
     */
    @GetMapping("/by-status-priority")
    @Operation(summary = "Obtener tareas por estado y prioridad", description = "Devuelve la lista de tareas correspondientes al estado y prioridad proporcionados.")
    @ApiResponse(responseCode = "200", description = "Tareas encontradas correctamente")
    @ApiResponse(responseCode = "400", description = "Datos de la tarea inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    public ResponseEntity<PagedResponseDTO<TaskResponseDTO>> getTasksByStatusAndPriority(
            @RequestParam TaskStatus status,
            @RequestParam TaskPriority priority,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt,desc") String sort) {
        PagedResponseDTO<TaskResponseDTO> tasks = taskService.findByStatusAndPriority(status, priority, page, size,
                sort);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Devuelve las tareas antes de una fecha determinada
     * 
     * @param date La fecha antes de la cual se buscan las tareas
     * @return ResponseEntity con la lista de tareas o 404 si no se encuentran
     */
    @Operation(summary = "Obtener tareas antes de una fecha", description = "Devuelve la lista de tareas que tienen una fecha de vencimiento antes de la fecha proporcionada.")
    @ApiResponse(responseCode = "200", description = "Tareas encontradas correctamente")
    @ApiResponse(responseCode = "400", description = "Datos de la tarea inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/before-date")
    public ResponseEntity<List<TaskResponseDTO>> getTasksBeforeDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        List<TaskResponseDTO> tasks = taskService.findByDueDateBefore(date);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Devuelve el número de tareas por estado
     * 
     * @param status El estado de las tareas
     * @return ResponseEntity con el número de tareas
     */
    @Operation(summary = "Obtener tareas por estado", description = "Devuelve el número de tareas que tienen un estado específico.")
    @ApiResponse(responseCode = "200", description = "Tareas encontradas correctamente")
    @ApiResponse(responseCode = "400", description = "Datos de la tarea inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/count-by-status")
    public ResponseEntity<Long> getTasksCountByStatus(@RequestParam TaskStatus status) {
        Long count = taskService.countByStatus(status);
        return ResponseEntity.ok(count);
    }

    /**
     * Crea una nueva tarea
     * 
     * @param task La tarea a crear
     * @return ResponseEntity con la tarea creada
     */
    @Operation(summary = "Crear una nueva tarea", description = "Crea una nueva tarea con los datos proporcionados.", requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Los datos de la nueva tarea", required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = TaskRequestDTO.class))))
    @ApiResponse(responseCode = "201", description = "Tarea creada correctamente")
    @ApiResponse(responseCode = "400", description = "Datos de la tarea inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping("")
    public ResponseEntity<TaskResponseDTO> createTask(@RequestBody @Valid TaskRequestDTO task) {
        TaskResponseDTO createdTask = taskService.create(task);
        return ResponseEntity.created(URI.create("/api/v1/tasks/" + createdTask.getId())).body(createdTask);
    }

    /**
     * Actualiza una tarea existente
     * 
     * @param id   El ID de la tarea a actualizar
     * @param task La tarea con los datos actualizados
     * @return ResponseEntity con la tarea actualizada o 404 si no se encuentra
     */
    @Operation(summary = "Actualizar una tarea existente", description = "Actualiza los datos de una tarea existente.", requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Los datos actualizados de la tarea", required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = TaskRequestDTO.class))))
    @ApiResponse(responseCode = "200", description = "Tarea actualizada correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TaskResponseDTO.class)))
    @ApiResponse(responseCode = "400", description = "Datos de la tarea inválidos", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(@PathVariable Long id, @RequestBody @Valid TaskRequestDTO task) {
        TaskResponseDTO updatedTask = taskService.update(id, task);
        return ResponseEntity.ok(updatedTask);
    }

    /**
     * Elimina una tarea por su ID
     * 
     * @param id El ID de la tarea a eliminar
     * @return ResponseEntity con el resultado de la operación
     */
    @Operation(summary = "Eliminar una tarea por su ID", description = "Elimina una tarea existente por su ID.")
    @ApiResponse(responseCode = "204", description = "Tarea eliminada correctamente", content = @Content(mediaType = "application/json", schema = @Schema(implementation = TaskResponseDTO.class)))
    @ApiResponse(responseCode = "400", description = "ID de la tarea inválido", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Tarea no encontrada", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }
}