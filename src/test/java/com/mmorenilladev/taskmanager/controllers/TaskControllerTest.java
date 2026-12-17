package com.mmorenilladev.taskmanager.controllers;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.text.MessageFormat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import com.mmorenilladev.taskmanager.dtos.request.TaskRequestDTO;
import com.mmorenilladev.taskmanager.exceptions.TaskNotFoundException;
import com.mmorenilladev.taskmanager.security.JwtService;
import com.mmorenilladev.taskmanager.services.TaskService;
import com.mmorenilladev.taskmanager.utils.TaskUtils;

import tools.jackson.databind.ObjectMapper;


/**
 * Clase de prueba para el controlador de tareas.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */

@WebMvcTest(TaskController.class)
@AutoConfigureMockMvc(addFilters = false)
public class TaskControllerTest {


        @MockitoBean
        private TaskService taskService;

        @MockitoBean
        private JwtService jwtService;

        @MockitoBean
        private UserDetailsService userDetailsService;


        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private ObjectMapper objectMapper;


        @Test
        @DisplayName("GET /api/v1/tasks - Devuelve lista páginada correctamente")
        void getTasks_shouldReturnPaginatedList_whenTasksExist() throws Exception {
                // Given
                when(taskService.findAll(1, 10, "createdAt,asc")).thenReturn(DataProvider.pageResponseMock());
                // When
                ResultActions result = mockMvc.perform(get("/api/v1/tasks")
                                .param("page", "1")
                                .param("size", "10")
                                .param("sort", "createdAt,asc"));
                // Then
                result.andExpect(status().isOk())
                                .andExpect(jsonPath("$.content.length()").value(3))
                                .andExpect(jsonPath("$.content[0].title").value("Task 1"))
                                .andExpect(jsonPath("$.content[0].description").value("Description 1"));

        }

  
        @Test
        @DisplayName("GET /api/v1/tasks/{id} - Devuelve la tarea cuando existe")
        void getTaskById_shouldReturnTask_whenTaskExists() throws Exception {
                // Given
                when(taskService.findById(1L)).thenReturn(DataProvider.taskMock());
                // When
                ResultActions result = mockMvc.perform(get("/api/v1/tasks/1"));
                // Then
                result.andExpect(status().isOk())
                                .andExpect(jsonPath("$.id").value(1L))
                                .andExpect(jsonPath("$.title").value("Task 1"))
                                .andExpect(jsonPath("$.description").value("Description 1"));
        }


        @Test
        @DisplayName("GET /api/v1/tasks/{id} - Devuelve 404 cuando la tarea no existe")
        void getTaskById_shouldReturn404_whenTaskNotFound() throws Exception {
                // Given
                Long id = 99L;
                when(taskService.findById(id)).thenThrow(new TaskNotFoundException(
                                MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, id)));
                // When
                ResultActions result = mockMvc.perform(get("/api/v1/tasks/{id}", id));
                // Then
                result.andExpect(status().isNotFound()).andExpect(jsonPath("$.message").value(
                                MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, id)));
        }

        @Test
        @DisplayName("POST /api/v1/tasks - Crea la tarea con un body válido")
        void createTask_shouldCreateTask_whenValidBodyIsProvided() throws Exception {
                // Given
                when(taskService.create(DataProvider.newTaskMock())).thenReturn(DataProvider.taskMock());
                // When
                ResultActions result = mockMvc.perform(post("/api/v1/tasks")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(DataProvider.newTaskMock())));
                // Then
                result.andExpect(status().isCreated())
                                .andExpect(jsonPath("$.id").value(1L))
                                .andExpect(jsonPath("$.title").value("Task 1"))
                                .andExpect(jsonPath("$.description").value("Description 1"));
        }

        @Test
        @DisplayName("POST /api/v1/tasks - Devuelve 400 cuando el título está vacío")
        void createTask_shouldReturn400_whenTitleIsEmpty() throws Exception {
                // Given
                TaskRequestDTO newTask = DataProvider.newTaskMockWithEmptyTitle();
                when(taskService.create(newTask)).thenReturn(DataProvider.taskMock());
                // When
                ResultActions result = mockMvc.perform(post("/api/v1/tasks")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(newTask)));
                // Then
                result.andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.detalles[0]")
                                                .value("title: " + TaskUtils.TASK_TITLE_NOT_BLANK_MESSAGE));
        }


        @Test
        @DisplayName("POST /api/v1/tasks - Devuelve 400 cuando el status es inválido")
        void createTask_shouldReturn400_whenStatusIsInvalid() throws Exception {
                // Given
                String requestJson = """
                                {
                                  "title": "Task 1",
                                  "description": "Description 1",
                                  "status": "CANCELLED",
                                  "priority": "MEDIUM"
                                }
                                """;
                // When
                ResultActions result = mockMvc.perform(post("/api/v1/tasks")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(requestJson));
                // Then
                result.andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.message")
                                                .value("El valor 'CANCELLED' no es válido para el campo 'status'"));
        }

  
        @Test
        @DisplayName("PUT /api/v1/tasks/{id} - Actualiza la tarea cuando existe")
        void updateTask_shouldUpdateTask_whenTaskExists() throws Exception {
                // Given
                Long id = 1L;
                TaskRequestDTO updateTask = DataProvider.newTaskMock();
                when(taskService.update(id, updateTask)).thenReturn(DataProvider.taskMock());
                // When
                ResultActions result = mockMvc.perform(put("/api/v1/tasks/{id}", id)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(updateTask)));
                // Then
                result.andExpect(status().isOk())
                                .andExpect(jsonPath("$.id").value(1L))
                                .andExpect(jsonPath("$.title").value("Task 1"))
                                .andExpect(jsonPath("$.description").value("Description 1"));
        }


        @Test
        @DisplayName("PUT /api/v1/tasks/{id} - Devuelve 404 cuando la tarea no existe")
        void updateTask_shouldReturn404_whenTaskDoesNotExist() throws Exception {
                // Given
                Long id = 99L;
                TaskRequestDTO updateTask = DataProvider.newTaskMock();
                when(taskService.update(id, updateTask)).thenThrow(new TaskNotFoundException(
                                MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, id)));
                // When
                ResultActions result = mockMvc.perform(put("/api/v1/tasks/{id}", id)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(updateTask)));
                // Then
                result.andExpect(status().isNotFound())
                                .andExpect(jsonPath("$.message")
                                                .value(MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, id)));
        }


        @Test
        @DisplayName("DELETE /api/v1/tasks/{id} - Elimina la tarea cuando existe")
        void deleteTask_shouldDeleteTask_whenTaskExists() throws Exception {
                // Given
                Long id = 1L;
                when(taskService.delete(id)).thenReturn(DataProvider.taskMock());
                // When
                ResultActions result = mockMvc.perform(delete("/api/v1/tasks/{id}", id));
                // Then
                result.andExpect(status().isNoContent());
                verify(taskService).delete(id);
        }


        @Test
        @DisplayName("DELETE /api/v1/tasks/{id} - Devuelve 404 cuando la tarea no existe")
        void deleteTask_shouldReturn404_whenTaskDoesNotExist() throws Exception {
                // Given
                Long id = 99L;
                when(taskService.delete(id)).thenThrow(new TaskNotFoundException(
                                MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, id)));
                // When
                ResultActions result = mockMvc.perform(delete("/api/v1/tasks/{id}", id));
                // Then
                result.andExpect(status().isNotFound())
                                .andExpect(jsonPath("$.message")
                                                .value(MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, id)));
        }
}