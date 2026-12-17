package com.mmorenilladev.taskmanager.config;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.mmorenilladev.taskmanager.exceptions.ErrorResponse;
import com.mmorenilladev.taskmanager.security.JwtAuthFilter;
import com.mmorenilladev.taskmanager.utils.TaskUtils;

import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

/**
 * Configuración de seguridad
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final ObjectMapper objectMapper;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter, ObjectMapper objectMapper) {
        this.jwtAuthFilter = jwtAuthFilter;
        this.objectMapper = objectMapper;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(authz -> authz
                .requestMatchers("/**/auth/login").permitAll()
                .requestMatchers("/swagger-ui.html").permitAll()
                .requestMatchers("/swagger-ui/**").permitAll()
                .requestMatchers("/v3/api-docs/**").permitAll()
                .requestMatchers("/tasks").permitAll()
                .requestMatchers("/**/auth/register").permitAll()
                .anyRequest().authenticated())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(csrf -> csrf.disable())
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint((request, response, authException) -> {
                            writeErrorResponse(response, 401, TaskUtils.AUTH_ERROR_MESSAGE, objectMapper,
                                    List.of(TaskUtils.AUTH_401_BODY_MESSAGE));
                        })
                        .accessDeniedHandler((req, res, e) -> {
                            writeErrorResponse(res, 403, TaskUtils.AUTH_403_ERROR_MESSAGE, objectMapper,
                                    List.of(TaskUtils.AUTH_403_BODY_MESSAGE));
                        }));
        return http.build();
    }

    private static void writeErrorResponse(HttpServletResponse response, int status, String message,
            ObjectMapper objectMapper, List<String> details)
            throws IOException {
        response.setStatus(status);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now(ZoneId.systemDefault()))
                .error(message)
                .status(status)
                .detalles(details)
                .build();
        response.getWriter().write(objectMapper.writeValueAsString(error));
    }
}
