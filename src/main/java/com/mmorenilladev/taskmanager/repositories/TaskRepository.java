package com.mmorenilladev.taskmanager.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mmorenilladev.taskmanager.models.Task;
import com.mmorenilladev.taskmanager.models.TaskPriority;
import com.mmorenilladev.taskmanager.models.TaskStatus;

/**
 * 
 * Repositorio de tareas.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Busca tareas por estado.
     * 
     * @param status El estado de las tareas a buscar.
     * @return Una lista de tareas con el estado especificado.
     */
    List<Task> findByStatus(TaskStatus status);

    /**
     * Busca tareas por prioridad.
     * 
     * @param priority La prioridad de las tareas a buscar.
     * @return Una lista de tareas con la prioridad especificada.
     */
    List<Task> findByPriority(TaskPriority priority);

    /**
     * Busca tareas por estado y prioridad.
     * 
     * @param status   El estado de las tareas a buscar.
     * @param priority La prioridad de las tareas a buscar.
     * @param pageable Objeto Pageable con la información de paginación.
     * @return Una página de tareas con el estado y la prioridad especificados.
     */
    Page<Task> findByStatusAndPriority(TaskStatus status, TaskPriority priority, Pageable pageable);

    /**
     * Busca tareas por ID de categoría.
     * 
     * @param categoryId El ID de la categoría de las tareas a buscar.
     * @param pageable   Objeto Pageable con la información de paginación.
     * @return Una página de tareas con la categoría especificada.
     */
    @Query("SELECT t FROM Task t WHERE t.category.id = :categoryId")
    Page<Task> findByCategoryId(@Param("categoryId") Long categoryId, Pageable pageable);

    /**
     * Busca tareas por ID de tag.
     * 
     * @param tagId    El ID del tag de las tareas a buscar.
     * @param pageable Objeto Pageable con la información de paginación.
     * @return Una página de tareas con el tag especificado.
     */
    @Query("SELECT t FROM Task t JOIN t.tags tag WHERE tag.id = :tagId")
    Page<Task> findByTagId(@Param("tagId") Long tagId, Pageable pageable);

    /**
     * Busca tareas por fecha de vencimiento antes de una fecha específica.
     * 
     * @param date La fecha antes de la cual buscar las tareas.
     * @return Una lista de tareas con fecha de vencimiento antes de la fecha
     *         especificada.
     */
    @Query("SELECT t FROM Task t WHERE t.dueDate < :date")
    List<Task> findByDueDateBefore(@Param("date") LocalDate date);

    /**
     * Cuenta tareas por estado.
     * 
     * @param status El estado de las tareas a contar.
     * @return El número de tareas con el estado especificado.
     */
    @Query("SELECT COUNT(t) FROM Task t WHERE t.status = :status")
    Long countByStatus(@Param("status") TaskStatus status);

}
