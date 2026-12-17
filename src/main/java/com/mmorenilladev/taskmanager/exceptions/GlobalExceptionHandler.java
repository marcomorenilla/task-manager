package com.mmorenilladev.taskmanager.exceptions;

import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.data.core.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.mmorenilladev.taskmanager.utils.TaskUtils;

import jakarta.servlet.http.HttpServletRequest;
import tools.jackson.databind.exc.InvalidFormatException;

/**
 * Clase que maneja las excepciones globales de la aplicación.
 *
 * @author Marco Antonio Morenilla
 * @version 1.0
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Método que genera una respuesta de error.
     *
     * @param status   El estado HTTP
     * @param message  El mensaje de error
     * @param req      La solicitud HTTP
     * @param detalles Los detalles del error
     * @return Una respuesta HTTP con el error
     */
    public ResponseEntity<ErrorResponse> handleException(HttpStatus status, String message, HttpServletRequest req,
            List<String> detalles) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now(ZoneId.systemDefault()))
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(message)
                .path(req.getRequestURI())
                .detalles(detalles)
                .build();
        return ResponseEntity.status(status).body(errorResponse);
    }

    /**
     * Método para manejar la excepción TaskNotFoundException.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */
    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleTaskNotFound(TaskNotFoundException ex, HttpServletRequest req) {
        return handleException(HttpStatus.NOT_FOUND, ex.getMessage(), req, null);
    }

    /**
     * Método para manejar la excepción NoSuchElementException.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorResponse> handleNoSuchElement(NoSuchElementException ex, HttpServletRequest req) {
        return handleException(HttpStatus.NOT_FOUND, ex.getMessage(), req, null);
    }

    /**
     * Método para manejar la excepción PageSizeException.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */
    @ExceptionHandler(PageSizeException.class)
    public ResponseEntity<ErrorResponse> handlePageSize(PageSizeException ex, HttpServletRequest req) {
        return handleException(HttpStatus.BAD_REQUEST, ex.getMessage(), req, null);
    }

    /**
     * Método para manejar la excepción MethodArgumentNotValidException.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
            HttpServletRequest req) {
        List<String> detalles = new ArrayList<>();
        for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
            detalles.add(fe.getField() + ": " + fe.getDefaultMessage());
        }
        for (ObjectError oe : ex.getBindingResult().getGlobalErrors()) {
            detalles.add(oe.getDefaultMessage());
        }
        return handleException(HttpStatus.BAD_REQUEST, TaskUtils.VALIDATION_GENERIC_ERROR, req, detalles);
    }

    /**
     * Método para manejar la excepción HttpMessageNotReadableException.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException ex,
            HttpServletRequest req) {
        String mensaje = "El cuerpo de la petición no es un JSON válido";
        if (ex.getCause() instanceof InvalidFormatException) {
            InvalidFormatException ife = (InvalidFormatException) ex.getCause();
            String campo = ife.getPath().isEmpty() ? "desconocido"
                    : ife.getPath().get(ife.getPath().size() - 1).getPropertyName();
            mensaje = "El valor '" + ife.getValue() + "' no es válido para el campo '" + campo + "'";
        }
        return handleException(HttpStatus.BAD_REQUEST, mensaje, req, null);

    }

    /**
     * Método para manejar la excepción IllegalArgumentException.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex,
            HttpServletRequest req) {
        return handleException(HttpStatus.BAD_REQUEST, ex.getMessage(), req, null);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentTypeMismatch(
            MethodArgumentTypeMismatchException ex, HttpServletRequest req) {
        String message = String.format(
                "El valor '%s' no es del tipo correcto para el parámetro '%s'",
                ex.getValue(),
                ex.getName());
        return handleException(HttpStatus.BAD_REQUEST, message, req, null);
    }

    /**
     * Método para manejar la excepción MissingServletRequestParameterException.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> handleMissingServletRequestParameter(
            MissingServletRequestParameterException ex,
            HttpServletRequest req) {
        return handleException(HttpStatus.BAD_REQUEST, ex.getMessage(), req, null);
    }

    /**
     * Método para manejar la excepción PropertyReferenceException.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */
    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<ErrorResponse> handlePropertyReference(PropertyReferenceException ex,
            HttpServletRequest req) {
        String[] cause = ex.getMessage().split(" ");
        String message = String.format("Criterio de ordenación inexistente: %s para la entidad %s", cause[2],
                cause[cause.length - 1]);
        return handleException(HttpStatus.BAD_REQUEST, message, req, null);
    }

    /**
     * Método para manejar la excepción NoResourceFoundException.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoResourceFound(NoResourceFoundException ex,
            HttpServletRequest req) {
        String message = MessageFormat.format(TaskUtils.RESOURCE_NOT_FOUND_MESSAGE, req.getRequestURI());
        return handleException(HttpStatus.NOT_FOUND, message, req, null);
    }

    /**
     * Método para manejar la excepción AccessDeniedException.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> handleAuthentication(AuthenticationException ex,
            HttpServletRequest req) {
        return handleException(HttpStatus.UNAUTHORIZED, "Error de autenticación", req,
                List.of(ex.getMessage()));
    }

    /**
     * Método para manejar la excepción AccessDeniedException.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAccessDenied(AccessDeniedException ex,
            HttpServletRequest req) {
        return handleException(HttpStatus.FORBIDDEN, TaskUtils.AUTH_403_BODY_MESSAGE, req, null);
    }

    /**
     * Método para manejar la excepción Exception.
     *
     * @param ex  La excepción lanzada
     * @param req La solicitud HTTP
     * @return Una respuesta HTTP con el error
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex, HttpServletRequest req) {
        return handleException(HttpStatus.BAD_REQUEST, ex.getMessage(), req, null);
    }
}
