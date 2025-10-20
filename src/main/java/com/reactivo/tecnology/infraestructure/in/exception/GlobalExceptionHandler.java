package com.reactivo.tecnology.infraestructure.in.exception;

import com.reactivo.tecnology.domain.exceptions.DescriptionInvalidException;
import com.reactivo.tecnology.domain.exceptions.NameAlreadyExistsException;
import com.reactivo.tecnology.domain.exceptions.NameInvalidException;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    private String currentTraceId() {
        String traceId = MDC.get("traceId");
        return traceId != null ? traceId : "-";
    }

    @ExceptionHandler(NameAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleNameAlreadyExistsException(NameAlreadyExistsException ex, ServerWebExchange exchange) {
        log.error("Technology name already exists: {}", ex.getMessage());
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.CONFLICT.value())
                .code("DUPLICATE_RESOURCE")
                .error("Technology name already exists")
                .message(ex.getMessage())
                .path(exchange.getRequest().getPath().value())
                .traceId(currentTraceId())
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler({NameInvalidException.class, DescriptionInvalidException.class})
    public ResponseEntity<ErrorResponse> handleInvalidInputException(RuntimeException ex, ServerWebExchange exchange) {
        log.error("Validation error: {}", ex.getMessage());
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .code("INVALID_INPUT")
                .error("Invalid input data")
                .message(ex.getMessage())
                .path(exchange.getRequest().getPath().value())
                .traceId(currentTraceId())
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolation(DataIntegrityViolationException ex, ServerWebExchange exchange) {
        log.error("Data integrity violation: {}", ex.getMessage());
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.CONFLICT.value())
                .code("DUPLICATE_RESOURCE")
                .error("Data conflict")
                .message("Data integrity constraint violation")
                .path(exchange.getRequest().getPath().value())
                .traceId(currentTraceId())
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex, ServerWebExchange exchange) {
        log.error("Validation errors: {}", ex.getMessage());
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .code("INVALID_INPUT")
                .error("Validation errors")
                .message("Submitted data is not valid")
                .validationErrors(errors)
                .path(exchange.getRequest().getPath().value())
                .traceId(currentTraceId())
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex, ServerWebExchange exchange) {
        String errorId = java.util.UUID.randomUUID().toString();
        log.error("Unhandled exception [{}] path={} traceId={}", errorId, exchange.getRequest().getPath().value(), currentTraceId(), ex);
        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .code("INTERNAL_ERROR")
                .error("Internal server error")
                .message("An unexpected error occurred")
                .path(exchange.getRequest().getPath().value())
                .traceId(currentTraceId())
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
