package com.mmorenilladev.taskmanager.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mmorenilladev.taskmanager.dtos.request.TaskRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.PagedResponseDTO;
import com.mmorenilladev.taskmanager.dtos.response.TaskResponseDTO;
import com.mmorenilladev.taskmanager.exceptions.TaskNotFoundException;
import com.mmorenilladev.taskmanager.models.Category;
import com.mmorenilladev.taskmanager.models.Tag;
import com.mmorenilladev.taskmanager.models.Task;
import com.mmorenilladev.taskmanager.repositories.CategoryRepository;
import com.mmorenilladev.taskmanager.repositories.TagRepository;
import com.mmorenilladev.taskmanager.repositories.TaskRepository;
import com.mmorenilladev.taskmanager.services.impl.TaskServiceImpl;


/**
 * Clase de prueba para la clase TaskService.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */


@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas para TaskServiceImpl")
public class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;


    @Mock
    private CategoryRepository categoryRepository;


    @Mock
    private TagRepository tagRepository;


    @InjectMocks
    private TaskServiceImpl taskServiceImpl;


    @Test
    @DisplayName("Test findAll - debe retornar tareas paginadas")
    void findAll_shouldReturnPagedTasks_whenRepositoryHasTasks() {
        // Given
        Page<Task> page = DataProvider.pagedMock();

        when(taskRepository.findAll(any(Pageable.class)))
                .thenReturn(page);

        // When
        PagedResponseDTO<TaskResponseDTO> actual = taskServiceImpl.findAll(1, 10, "createdAt,desc");

        // Then
        assertEquals(1, actual.getContent().size());
    }


    @Test
    @DisplayName("Test findById - debe retornar la tarea cuando existe")
    void findById_shouldReturnTask_whenTaskExists() {
        // Given
        Task task = DataProvider.taskMock();

        when(taskRepository.findById(any(Long.class)))
                .thenReturn(Optional.of(task));

        // When
        TaskResponseDTO actual = taskServiceImpl.findById(1L);

        // Then
        assertEquals("Tarea 1", actual.getTitle());
    }


    @Test
    @DisplayName("Test findById - debe lanzar TaskNotFoundException cuando no existe")
    void findById_shouldThrowTaskNotFoundException_whenTaskDoesNotExist() {
        // Given
        when(taskRepository.findById(any(Long.class)))
                .thenReturn(Optional.empty());

        // When & Then
        assertThrows(TaskNotFoundException.class, () -> taskServiceImpl.findById(1L));
    }


    @Test
    @DisplayName("Test create - debe crear y devolver la tarea correctamente")
    void create_shouldCreateAndReturnTask_whenTaskIsCreated() {
        // Given
        Task task = DataProvider.taskMock();
        TaskRequestDTO taskRequestDTO = TaskRequestDTO.builder()
                .title("Tarea 1")
                .description("Tarea 1")
                .build();

        when(taskRepository.save(any(Task.class)))
                .thenReturn(task);

        // When
        TaskResponseDTO actual = taskServiceImpl.create(taskRequestDTO);

        // Then
        assertEquals("Tarea 1", actual.getTitle());
    }

    @Test
    @DisplayName("Test createArgumentCaptor - debe crear y devolver la tarea correctamente")
    void createArgumentCaptor_shouldCreateAndReturnTask_whenTaskIsCreated() {
        // Given
        when(taskRepository.save(any(Task.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        when(categoryRepository.findById(any(Long.class)))
                .thenReturn(Optional.of(new Category(1L, "category", "Descripción de la categoría", null)));
        when(tagRepository.findById(anyLong())).thenReturn(Optional.of(new Tag(1L, "bug", null)));
        // When
        taskServiceImpl.create(DataProvider.newTaskMock());

        // Then
        ArgumentCaptor<Task> taskCaptor = ArgumentCaptor.forClass(Task.class);
        verify(taskRepository).save(taskCaptor.capture());
        assertEquals("Tarea creada", taskCaptor.getValue().getTitle());
    }


    @Test
    @DisplayName("Test update - debe actualizar y devolver la tarea cuando existe")
    void update_shouldUpdateAndReturnTask_whenTaskExists() {
        // Given
        Task task = DataProvider.taskMock();
        TaskRequestDTO taskRequestDTO = TaskRequestDTO.builder()
                .title("Tarea actualizada")
                .description("Tarea actualizada")
                .categoryId(1L)
                .tagIds(List.of(1L))
                .build();

        when(taskRepository.findById(any(Long.class))).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenReturn(task);

        when(categoryRepository.findById(any(Long.class)))
                .thenReturn(Optional.of(DataProvider.categoryMock()));
        when(tagRepository.findById(anyLong())).thenReturn(Optional.of(DataProvider.tagMock()));

        // When
        TaskResponseDTO actual = taskServiceImpl.update(1L, taskRequestDTO);

        // Then
        verify(taskRepository).save(any(Task.class));
        assertEquals("Tarea actualizada", actual.getTitle());
    }


    @Test
    @DisplayName("Test updateArgumentCaptor - debe actualizar y devolver la tarea cuando existe")
    void updateArgumentCaptor_shouldUpdateAndReturnTask_whenTaskExists() {
        // Given
        Task task = DataProvider.taskMock();
        TaskRequestDTO taskRequestDTO = TaskRequestDTO.builder()
                .title("Tarea actualizada")
                .description("Tarea actualizada")
                .categoryId(1L)
                .tagIds(List.of(1L))
                .build();

        when(taskRepository.findById(any(Long.class))).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenAnswer(inv -> inv.getArgument(0));

        when(categoryRepository.findById(any(Long.class))).thenReturn(Optional.of(DataProvider.categoryMock()));
        when(tagRepository.findById(anyLong())).thenReturn(Optional.of(DataProvider.tagMock()));
        // When
        taskServiceImpl.update(1L, taskRequestDTO);

        // Then
        ArgumentCaptor<Task> taskCaptor = ArgumentCaptor.forClass(Task.class);
        verify(taskRepository).save(taskCaptor.capture());
        assertEquals("Tarea actualizada", taskCaptor.getValue().getTitle());
    }


    @Test
    @DisplayName("Test update - debe lanzar TaskNotFoundException cuando no existe")
    void update_shouldThrowTaskNotFoundException_whenTaskDoesNotExist() {
        // Given
        TaskRequestDTO taskRequestDTO = TaskRequestDTO.builder()
                .title("Tarea actualizada")
                .description("Tarea actualizada")
                .build();

        when(taskRepository.findById(any(Long.class))).thenReturn(Optional.empty());

        // When & Then
        assertThrows(TaskNotFoundException.class, () -> taskServiceImpl.update(1L, taskRequestDTO));
    }


    @Test
    @DisplayName("Test delete - debe eliminar la tarea cuando existe")
    void delete_shouldDeleteTask_whenTaskExists() {
        // Given
        Task task = DataProvider.taskMock();
        when(taskRepository.findById(any(Long.class))).thenReturn(Optional.of(task));
        doNothing().when(taskRepository).delete(any(Task.class));

        // When
        taskServiceImpl.delete(1L);

        // Then
        ArgumentCaptor<Task> taskCaptor = ArgumentCaptor.forClass(Task.class);
        verify(taskRepository).delete(taskCaptor.capture());
        assertEquals(task, taskCaptor.getValue());
    }

    @Test
    @DisplayName("Test delete - debe lanzar TaskNotFoundException cuando no existe")
    void delete_shouldThrowTaskNotFoundException_whenTaskDoesNotExist() {
        // Given
        when(taskRepository.findById(any(Long.class))).thenReturn(Optional.empty());

        // When & Then
        assertThrows(TaskNotFoundException.class, () -> taskServiceImpl.delete(1L));
    }
}
