package com.sigla.sigla_backend.inventory.infrastructure.in.web.equipment;

import com.sigla.sigla_backend.inventory.domain.exception.EquipmentCategoryNotValidException;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentAlreadyExistsException;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentNotFoundException;
import com.sigla.sigla_backend.inventory.domain.exception.LaboratoryNotValidException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationAlreadyAssignedException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationDoesNotBelongToLaboratoryException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationNotValidException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice(assignableTypes = EquipmentController.class)
public class EquipmentExceptionHandler {

    @ExceptionHandler(EquipmentNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(EquipmentNotFoundException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler({
            EquipmentAlreadyExistsException.class,
            WorkstationAlreadyAssignedException.class
    })
    public ResponseEntity<ApiErrorResponse> handleConflict(RuntimeException exception) {
        return build(HttpStatus.CONFLICT, exception.getMessage(), List.of());
    }

    @ExceptionHandler({
            LaboratoryNotValidException.class,
            EquipmentCategoryNotValidException.class,
            WorkstationNotValidException.class,
            WorkstationDoesNotBelongToLaboratoryException.class
    })
    public ResponseEntity<ApiErrorResponse> handleBadRequest(RuntimeException exception) {
        return build(HttpStatus.BAD_REQUEST, exception.getMessage(), List.of());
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
