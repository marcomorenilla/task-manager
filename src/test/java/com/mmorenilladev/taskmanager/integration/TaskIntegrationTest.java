package com.mmorenilladev.taskmanager.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.text.MessageFormat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.client.RestTestClient;

import com.mmorenilladev.taskmanager.dtos.request.LoginRequestDTO;
import com.mmorenilladev.taskmanager.dtos.request.TaskRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.LoginResponseDTO;
import com.mmorenilladev.taskmanager.dtos.response.PagedResponseDTO;
import com.mmorenilladev.taskmanager.dtos.response.TaskResponseDTO;
import com.mmorenilladev.taskmanager.exceptions.ErrorResponse;
import com.mmorenilladev.taskmanager.models.AppUser;
import com.mmorenilladev.taskmanager.models.Role;
import com.mmorenilladev.taskmanager.repositories.AppUserRepository;
import com.mmorenilladev.taskmanager.repositories.TaskRepository;
import com.mmorenilladev.taskmanager.utils.TaskUtils;


/**
 * Pruebas de integración para la API de tareas.
 *
 * @author Marco Antonio Morenilla Alonso
 * @version 1.0.0
 */
@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class TaskIntegrationTest {

        @Autowired
        private RestTestClient restTestClient;

        @Autowired
        private TaskRepository taskRepository;

        @Autowired
        private AppUserRepository appUserRepository;

        @Autowired
        private PasswordEncoder passwordEncoder;

        private RestTestClient authenticatedClient;

        @Value("${admin.username}")
        private String adminUsername;

        @Value("${admin.password}")
        private String adminPassword;

        /**
         * Inicia sesión para las pruebas que requieren autenticación y limpia las
         * tareas.
         */
        @BeforeEach
        void setUp() {
                LoginResponseDTO loginResponse = readBody(
                                restTestClient.post()
                                                .uri("/api/v1/auth/login")
                                                .body(DataProvider.getLoginRequest(adminUsername, adminPassword))
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.OK),
                                LoginResponseDTO.class);

                assertNotNull(loginResponse);
                authenticatedClient = withToken(loginResponse.getAccessToken());
                taskRepository.deleteAll();
        }

        /**
         * Comprueba el ciclo de vida de una tarea y las respuestas para IDs
         * inexistentes.
         */
        @Test
        @DisplayName("El ciclo de vida de una tarea devuelve el estado correcto en cada paso")
        void testLifecycleOfATask_ShouldReturnCorrectStatusInEachStep() {
                // given
                Long notFoundId = 999L;

                // when
                TaskResponseDTO createdTask = readBody(
                                authenticatedClient.post()
                                                .uri("/api/v1/tasks")
                                                .body(DataProvider.getTaskRequest())
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.CREATED),
                                TaskResponseDTO.class);

                // then
                assertNotNull(createdTask);
                assertNotNull(createdTask.getId());

                // when
                TaskResponseDTO retrievedTask = readBody(
                                authenticatedClient.get()
                                                .uri("/api/v1/tasks/{id}", createdTask.getId())
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.OK),
                                TaskResponseDTO.class);

                // then
                assertNotNull(retrievedTask);
                assertEquals(createdTask.getTitle(), retrievedTask.getTitle());

                // when
                ErrorResponse getNotFoundError = readBody(
                                authenticatedClient.get()
                                                .uri("/api/v1/tasks/{id}", notFoundId)
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.NOT_FOUND),
                                ErrorResponse.class);

                // then
                assertNotNull(getNotFoundError);
                assertEquals(
                                MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, notFoundId),
                                getNotFoundError.getMessage());

                // when
                TaskRequestDTO updateRequest = DataProvider.getTaskRequest();
                updateRequest.setTitle("Updated Task");

                TaskResponseDTO updatedTask = readBody(
                                authenticatedClient.put()
                                                .uri("/api/v1/tasks/{id}", createdTask.getId())
                                                .body(updateRequest)
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.OK),
                                TaskResponseDTO.class);

                // then
                assertNotNull(updatedTask);
                assertNotNull(updatedTask.getId());
                assertEquals("Updated Task", updatedTask.getTitle());

                // when
                TaskRequestDTO missingTaskUpdate = DataProvider.getTaskRequest();
                missingTaskUpdate.setTitle("Updated Task Not Found");

                ErrorResponse updateNotFoundError = readBody(
                                authenticatedClient.put()
                                                .uri("/api/v1/tasks/{id}", notFoundId)
                                                .body(missingTaskUpdate)
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.NOT_FOUND),
                                ErrorResponse.class);

                // then
                assertNotNull(updateNotFoundError);
                assertEquals(
                                MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, notFoundId),
                                MessageFormat.format(updateNotFoundError.getMessage(), notFoundId));

                // when
                authenticatedClient.delete()
                                .uri("/api/v1/tasks/{id}", createdTask.getId())
                                .exchange()
                                .expectStatus().isEqualTo(HttpStatus.NO_CONTENT);

                // then
                ErrorResponse deleteNotFoundError = readBody(
                                authenticatedClient.delete()
                                                .uri("/api/v1/tasks/{id}", notFoundId)
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.NOT_FOUND),
                                ErrorResponse.class);

                assertNotNull(deleteNotFoundError);
                assertEquals(
                                MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, notFoundId),
                                deleteNotFoundError.getMessage());
        }

        /**
         * Comprueba que una petición con un título vacío devuelve HTTP 400.
         */
        @Test
        @DisplayName("POST /api/v1/tasks devuelve 400 cuando el título está vacío")
        void testPostTasks_shouldReturnBadRequest_WhenTitleEmpty() {
                // given
                TaskRequestDTO taskRequest = DataProvider.getTaskRequest();
                taskRequest.setTitle("");

                // when
                ErrorResponse error = readBody(
                                authenticatedClient.post()
                                                .uri("/api/v1/tasks")
                                                .body(taskRequest)
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.BAD_REQUEST),
                                ErrorResponse.class);

                // then
                assertNotNull(error);
                assertEquals(
                                "title: " + TaskUtils.TASK_TITLE_NOT_BLANK_MESSAGE,
                                error.getDetalles().get(0));
        }

        /**
         * Comprueba que consultar una tarea inexistente devuelve HTTP 404.
         */
        @Test
        @DisplayName("GET /api/v1/tasks/{id} devuelve 404 cuando el ID no existe")
        void testGetTaskById_shouldReturnNotFound_WhenIdDoesNotExist() {
                // given
                Long id = 999L;

                // when
                ErrorResponse error = readBody(
                                authenticatedClient.get()
                                                .uri("/api/v1/tasks/{id}", id)
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.NOT_FOUND),
                                ErrorResponse.class);

                // then
                assertNotNull(error);
                assertEquals(
                                MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, id),
                                error.getMessage());
        }

        /**
         * Comprueba el filtro de tareas por estado y prioridad.
         */
        @Test
        @DisplayName("El filtro por estado y prioridad devuelve una página de tareas")
        void testGetTasksByStatusPriority_shouldReturnPagedResponse_WhenFilteringByStatusAndPriority() {
                // given
                taskRepository.save(DataProvider.getTask());

                // when
                PagedResponseDTO<TaskResponseDTO> response = readBody(
                                authenticatedClient.get()
                                                .uri("/api/v1/tasks/by-status-priority?status=PENDING&priority=HIGH")
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.OK),
                                new ParameterizedTypeReference<PagedResponseDTO<TaskResponseDTO>>() {
                                });

                // then
                assertNotNull(response);
                assertTrue(response.getContent().size() > 0);
        }

        /**
         * Comprueba que las peticiones sin token devuelven HTTP 401.
         */
        @Test
        @DisplayName("GET /api/v1/tasks devuelve 401 cuando no se proporciona un token")
        void testGetTasks_shouldReturnUnauthorized_WhenNoTokenIsProvided() {
                // given
                // El cliente base no incluye el token de autenticación.

                // when
                String responseBody = restTestClient.get()
                                .uri("/api/v1/tasks")
                                .exchange()
                                .expectStatus().isEqualTo(HttpStatus.UNAUTHORIZED)
                                .expectBody(String.class)
                                .returnResult()
                                .getResponseBody();

                // then
                assertNotNull(responseBody);
                assertTrue(responseBody.contains(TaskUtils.AUTH_401_BODY_MESSAGE));
        }

        /**
         * Comprueba que el registro guarda la contraseña cifrada y asigna el rol USER.
         */
        @Test
        @DisplayName("El registro guarda la contraseña con BCrypt y asigna el rol USER")
        void testRegister_shouldSavePasswordWithBcryptAndAssignUserRole() {
                // given
                LoginRequestDTO userRequest = new LoginRequestDTO();
                userRequest.setUsername("testuser");
                userRequest.setPassword("testpassword");

                // when
                LoginResponseDTO response = readBody(
                                restTestClient.post()
                                                .uri("/api/v1/auth/register")
                                                .body(userRequest)
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.CREATED),
                                LoginResponseDTO.class);

                // then
                assertNotNull(response);
                assertNotNull(response.getAccessToken());

                AppUser savedUser = appUserRepository.findByUsername(userRequest.getUsername()).orElseThrow();
                assertEquals(Role.USER, savedUser.getRole());
                assertTrue(passwordEncoder.matches(userRequest.getPassword(), savedUser.getPassword()));
                assertTrue(savedUser.getPassword().startsWith("$2"));
        }

        /**
         * Comprueba que un login con credenciales inválidas devuelve HTTP 401.
         */
        @Test
        @DisplayName("Un login inválido devuelve 401 con un ErrorResponse")
        void testLogin_shouldReturn401WithErrorResponseOnInvalidLogin() {
                // given
                LoginRequestDTO invalidLoginRequest = new LoginRequestDTO();
                invalidLoginRequest.setUsername("invaliduser");
                invalidLoginRequest.setPassword("invalidpassword");

                // when
                ErrorResponse error = readBody(
                                restTestClient.post()
                                                .uri("/api/v1/auth/login")
                                                .body(invalidLoginRequest)
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.UNAUTHORIZED),
                                ErrorResponse.class);

                // then
                assertNotNull(error);
                assertEquals("Error de autenticación", error.getMessage());
                assertNotNull(error.getDetalles());
                assertEquals(401, error.getStatus());
        }

        /**
         * Comprueba que un usuario USER no puede borrar tareas y un ADMIN sí puede.
         */
        @Test
        @DisplayName("USER recibe 403 al borrar una tarea y ADMIN recibe 204")
        void testDeleteTask_shouldReturn403ForUser() {
                // given
                LoginRequestDTO userRequest = LoginRequestDTO.builder()
                                .username("task-user")
                                .password("task-password")
                                .build();

                LoginResponseDTO registerResponse = readBody(
                                restTestClient.post()
                                                .uri("/api/v1/auth/register")
                                                .body(userRequest)
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.CREATED),
                                LoginResponseDTO.class);

                assertNotNull(registerResponse);
                RestTestClient userClient = withToken(registerResponse.getAccessToken());

                TaskResponseDTO createdTask = readBody(
                                userClient.post()
                                                .uri("/api/v1/tasks")
                                                .body(DataProvider.getTaskRequest())
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.CREATED),
                                TaskResponseDTO.class);

                assertNotNull(createdTask);
                Long taskId = createdTask.getId();

                // when
                userClient.delete()
                                .uri("/api/v1/tasks/{id}", taskId)
                                .exchange()
                                .expectStatus().isEqualTo(HttpStatus.FORBIDDEN);

                // then
                String adminToken = getAdminToken();
                withToken(adminToken).delete()
                                .uri("/api/v1/tasks/{id}", taskId)
                                .exchange()
                                .expectStatus().isEqualTo(HttpStatus.NO_CONTENT);
        }

        /**
         * Crea un cliente que envía el token JWT en todas sus peticiones.
         *
         * @param token token JWT de autenticación
         * @return cliente autenticado
         */
        private RestTestClient withToken(String token) {
                return restTestClient.mutate()
                                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                                .build();
        }

        /**
         * Inicia sesión como administrador y devuelve el token JWT.
         *
         * @return token JWT del administrador
         */
        private String getAdminToken() {
                LoginResponseDTO response = readBody(
                                restTestClient.post()
                                                .uri("/api/v1/auth/login")
                                                .body(DataProvider.getLoginRequest(adminUsername, adminPassword))
                                                .exchange()
                                                .expectStatus().isEqualTo(HttpStatus.OK),
                                LoginResponseDTO.class);

                assertNotNull(response);
                return response.getAccessToken();
        }

        /**
         * Decodifica el cuerpo de una respuesta HTTP.
         *
         * @param response respuesta HTTP
         * @param bodyType tipo de cuerpo esperado
         * @param <T>      tipo del cuerpo
         * @return cuerpo de la respuesta
         */
        private <T> T readBody(RestTestClient.ResponseSpec response, Class<T> bodyType) {
                return response.expectBody(bodyType).returnResult().getResponseBody();
        }

        /**
         * Decodifica el cuerpo genérico de una respuesta HTTP.
         *
         * @param response respuesta HTTP
         * @param bodyType referencia al tipo genérico esperado
         * @param <T>      tipo del cuerpo
         * @return cuerpo de la respuesta
         */
        private <T> T readBody(
                        RestTestClient.ResponseSpec response,
                        ParameterizedTypeReference<T> bodyType) {
                return response.expectBody(bodyType).returnResult().getResponseBody();
        }
}