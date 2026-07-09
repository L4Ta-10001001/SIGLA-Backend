package com.sigla.sigla_backend.laboratory.infrastructure.in.web.category;

import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryAlreadyExistsException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryHasLaboratoriesException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice(assignableTypes = LaboratoryCategoryController.class)
public class LaboratoryCategoryExceptionHandler {

    @ExceptionHandler(LaboratoryCategoryNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(LaboratoryCategoryNotFoundException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryCategoryAlreadyExistsException.class)
    public ResponseEntity<ApiErrorResponse> handleAlreadyExists(LaboratoryCategoryAlreadyExistsException exception) {
        return build(HttpStatus.CONFLICT, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryCategoryHasLaboratoriesException.class)
    public ResponseEntity<ApiErrorResponse> handleHasLaboratories(LaboratoryCategoryHasLaboratoriesException exception) {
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
