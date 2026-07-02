package com.sigla.sigla_backend.laboratory.infrastructure.in.web.laboratory;

import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCodeAlreadyExistsException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryHasSchedulesException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class LaboratoryExceptionHandler {

    @ExceptionHandler(LaboratoryNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleNotFound(LaboratoryNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorBody(ex.getMessage()));
    }

    @ExceptionHandler(LaboratoryCodeAlreadyExistsException.class)
    public ResponseEntity<Map<String, Object>> handleCodeExists(LaboratoryCodeAlreadyExistsException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorBody(ex.getMessage()));
    }

    @ExceptionHandler(LaboratoryHasSchedulesException.class)
    public ResponseEntity<Map<String, Object>> handleHasSchedules(LaboratoryHasSchedulesException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorBody(ex.getMessage()));
    }

    private Map<String, Object> errorBody(String message) {
        return Map.of(
                "timestamp", Instant.now().toString(),
                "error", message
        );
    }
}