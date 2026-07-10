package com.sigla.sigla_backend.inventory.infrastructure.in.web.workstation;

import com.sigla.sigla_backend.inventory.domain.exception.LaboratoryCapacityExceededException;
import com.sigla.sigla_backend.inventory.domain.exception.LaboratoryNotValidException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationAlreadyExistsException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationNotFoundException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationPositionAlreadyOccupiedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice(assignableTypes = WorkstationController.class)
public class WorkstationExceptionHandler {

    @ExceptionHandler(WorkstationNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(WorkstationNotFoundException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler(WorkstationAlreadyExistsException.class)
    public ResponseEntity<ApiErrorResponse> handleConflict(WorkstationAlreadyExistsException exception) {
        return build(HttpStatus.CONFLICT, exception.getMessage(), List.of());
    }

    @ExceptionHandler(WorkstationPositionAlreadyOccupiedException.class)
    public ResponseEntity<ApiErrorResponse> handlePositionConflict(WorkstationPositionAlreadyOccupiedException exception) {
        return build(HttpStatus.CONFLICT, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidLaboratory(LaboratoryNotValidException exception) {
        return build(HttpStatus.BAD_REQUEST, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryCapacityExceededException.class)
    public ResponseEntity<ApiErrorResponse> handleCapacityExceeded(LaboratoryCapacityExceededException exception) {
        return build(HttpStatus.CONFLICT, exception.getMessage(), List.of());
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
