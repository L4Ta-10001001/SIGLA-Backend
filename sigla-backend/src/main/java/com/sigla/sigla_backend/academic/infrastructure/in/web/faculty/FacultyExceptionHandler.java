package com.sigla.sigla_backend.academic.infrastructure.in.web.faculty;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sigla.sigla_backend.academic.domain.exception.FacultyAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.exception.FacultyHasProgramsException;
import com.sigla.sigla_backend.academic.domain.exception.FacultyNotFoundException;

@RestControllerAdvice(assignableTypes = FacultyController.class)
public class FacultyExceptionHandler {

    @ExceptionHandler(FacultyNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(FacultyNotFoundException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler(FacultyAlreadyExistsException.class)
    public ResponseEntity<ApiErrorResponse> handleConflict(FacultyAlreadyExistsException exception) {
        return build(HttpStatus.CONFLICT, exception.getMessage(), List.of());
    }

    @ExceptionHandler(FacultyHasProgramsException.class)
    public ResponseEntity<ApiErrorResponse> handleUnprocessable(FacultyHasProgramsException exception) {
        return build(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), List.of());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidDomainValue(IllegalArgumentException exception) {
        return build(HttpStatus.BAD_REQUEST, exception.getMessage(), List.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidation(MethodArgumentNotValidException exception) {
        var details = exception.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error -> error.getField() + ": " + error.getDefaultMessage())
            .toList();

        return build(HttpStatus.BAD_REQUEST, "La validacion de la solicitud fallo", details);
    }

    private ResponseEntity<ApiErrorResponse> build(HttpStatus status, String message, List<String> details) {
        return ResponseEntity.status(status)
            .body(new ApiErrorResponse(Instant.now(), status.value(), status.getReasonPhrase(), message, details));
    }

    public record ApiErrorResponse(
            Instant timestamp,
            int status,
            String error,
            String message,
            List<String> details) {
    }
}
