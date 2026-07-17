package org.example.resfullapiite.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.resfullapiite.dto.ErrorResponse;
import org.example.resfullapiite.exception.KeycloakOperationException;
import org.example.resfullapiite.exception.NotfoundException;
import org.example.resfullapiite.exception.ResourceAlreadyExistException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@Slf4j
@RestControllerAdvice
public class RestControllerAdvisor {
    @ExceptionHandler(ResourceAlreadyExistException.class)
    public ResponseEntity<ErrorResponse<?>> handleResourceAlreadyExistException(ResourceAlreadyExistException exception) {
        return buildResponse(HttpStatus.CONFLICT, exception.getMessage(), null);
    }

    @ExceptionHandler(NotfoundException.class)
    public ResponseEntity<ErrorResponse<?>> handleNotFoundException(NotfoundException exception) {
        return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage(), null);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ErrorResponse<?>> handleNoSuchElementException(NoSuchElementException exception) {
        return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage(), null);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse<?>> handleIllegalArgumentException(IllegalArgumentException exception) {
        return buildResponse(HttpStatus.BAD_REQUEST, exception.getMessage(), null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse<?>> handleMethodNotValidException(MethodArgumentNotValidException exception) {
        Map<String, String> errors = new LinkedHashMap<>();

        exception.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.putIfAbsent(error.getField(), error.getDefaultMessage())
                );

        return buildResponse(HttpStatus.BAD_REQUEST, "Provided data is invalid", errors);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse<?>> handleInvalidJson(HttpMessageNotReadableException exception) {
        log.warn("Invalid request body: {}", exception.getMessage());

        return buildResponse(HttpStatus.BAD_REQUEST, "Request body contains invalid or malformed JSON", null);
    }

    @ExceptionHandler(KeycloakOperationException.class)
    public ResponseEntity<ErrorResponse<?>> handleKeycloakOperationException(KeycloakOperationException exception) {
        log.error("Keycloak operation failed: {}", exception.getMessage(), exception);

        return buildResponse(HttpStatus.BAD_GATEWAY, exception.getMessage(), null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse<?>> handleException(Exception exception) {
        log.error("Unexpected application error", exception);

        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected internal server error occurred", null
        );
    }

    private ResponseEntity<ErrorResponse<?>> buildResponse(HttpStatus status, String message, Object errors) {
        ErrorResponse<?> response = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .message(message)
                .errors(errors)
                .status(status.value())
                .build();

        return ResponseEntity.status(status).body(response);
    }
}