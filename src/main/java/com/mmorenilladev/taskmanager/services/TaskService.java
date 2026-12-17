package com.mmorenilladev.taskmanager.services;

import java.time.LocalDate;
import java.util.List;

import com.mmorenilladev.taskmanager.dtos.request.TaskRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.PagedResponseDTO;
import com.mmorenilladev.taskmanager.dtos.response.TaskResponseDTO;
import com.mmorenilladev.taskmanager.models.TaskPriority;
import com.mmorenilladev.taskmanager.models.TaskStatus;

/**
 * Interfaz que define los métodos para la gestión de tareas.
 *
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public interface TaskService {

    /**
     * Obtiene todas las tareas.
     *
     * @return Lista de todas las tareas.
     */
    List<TaskResponseDTO> findAll();

    /**
     * Obtiene todas las tareas paginadas.
     * 
     * @param page
     * @param size
     * @param sort
     * @return
     */

    PagedResponseDTO<TaskResponseDTO> findAll(int page, int size, String sort);

    /**
     * Obtiene una tarea por su ID.
     *
     * @param id ID de la tarea a buscar.
     * @return Tarea encontrada
     * @throws TaskNotFoundException Si no se encuentra la tarea.
     */
    TaskResponseDTO findById(Long id);

    /**
     * Crea una nueva tarea.
     *
     * @param task Tarea a crear.
     * @return Tarea creada.
     */
    TaskResponseDTO create(TaskRequestDTO task);

    /**
     * Actualiza una tarea existente.
     *
     * @param id   ID de la tarea a actualizar.
     * @param task Tarea con los nuevos datos.
     * @return Tarea actualizada.
     * @throws TaskNotFoundException Si no se encuentra la tarea.
     */
    TaskResponseDTO update(Long id, TaskRequestDTO task);

    /**
     * Elimina una tarea por su ID.
     *
     * @param id ID de la tarea a eliminar.
     * @return Tarea eliminada.
     * @throws TaskNotFoundException Si no se encuentra la tarea.
     */

    TaskResponseDTO delete(Long id);

    /**
     * Busca tareas por estado.
     *
     * @param status El estado de las tareas a buscar.
     * @return Una lista de tareas con el estado especificado.
     * @throws TaskNotFoundException Si no se encuentra la tarea.
     */
    List<TaskResponseDTO> findByStatus(TaskStatus status);

    /**
     * Busca tareas por prioridad.
     *
     * @param priority La prioridad de las tareas a buscar.
     * @return Una lista de tareas con la prioridad especificada.
     * @throws TaskNotFoundException Si no se encuentra la tarea.
     */
    List<TaskResponseDTO> findByPriority(TaskPriority priority);

    /**
     * Busca tareas por estado y prioridad.
     *
     * @param status   El estado de las tareas a buscar.
     * @param priority La prioridad de las tareas a buscar.
     * @param page     El número de página.
     * @param size     El tamaño de la página.
     * @param sort     La columna por la que ordenar.
     * @throws PageSizeException Si el tamaño de la página no es válido.
     * @return Una página de tareas con el estado y la prioridad especificados.
     */
    PagedResponseDTO<TaskResponseDTO> findByStatusAndPriority(TaskStatus status, TaskPriority priority, int page,
            int size, String sort);

    /**
     * Busca tareas por ID de categoría.
     *
     * @param categoryId El ID de la categoría de las tareas a buscar.
     * @param page       El número de página.
     * @param size       El tamaño de la página.
     * @param sort       La columna por la que ordenar.
     * @throws PageSizeException Si el tamaño de la página no es válido.
     * @return Una página de tareas con la categoría especificada.
     */
    PagedResponseDTO<TaskResponseDTO> findByCategoryId(Long categoryId, int page, int size, String sort);

    /**
     * Busca tareas por ID de tag.
     *
     * @param tagId El ID del tag de las tareas a buscar.
     * @param page  El número de página.
     * @param size  El tamaño de la página.
     * @param sort  La columna por la que ordenar.
     * @throws PageSizeException Si el tamaño de la página no es válido.
     * @return Una página de tareas con el tag especificado.
     */

    PagedResponseDTO<TaskResponseDTO> findByTagId(Long tagId, int page, int size, String sort);

    /**
     * Busca tareas por fecha de vencimiento antes de una fecha específica.
     *
     * @param date La fecha antes de la cual buscar las tareas.
     * @return Una lista de tareas con fecha de vencimiento antes de la fecha
     *         especificada.
     * @throws TaskNotFoundException Si no se encuentra la tarea.
     */

    List<TaskResponseDTO> findByDueDateBefore(LocalDate date);

    /**
     * Cuenta tareas por estado.
     *
     * @param status El estado de las tareas a contar.
     * @return El número de tareas con el estado especificado.
     * @throws TaskNotFoundException Si no se encuentra la tarea.
     */
    Long countByStatus(TaskStatus status);

}
