package com.sigla.sigla_backend.incident.infrastructure.in.web.incident;

import com.sigla.sigla_backend.incident.domain.exception.EquipmentDoesNotBelongToLaboratoryException;
import com.sigla.sigla_backend.incident.domain.exception.EquipmentNotValidException;
import com.sigla.sigla_backend.incident.domain.exception.IncidentAlreadyExistsException;
import com.sigla.sigla_backend.incident.domain.exception.IncidentNotFoundException;
import com.sigla.sigla_backend.incident.domain.exception.IncidentSolutionRequiredException;
import com.sigla.sigla_backend.incident.domain.exception.IncidentTypeNotValidException;
import com.sigla.sigla_backend.incident.domain.exception.InvalidIncidentStatusTransitionException;
import com.sigla.sigla_backend.incident.domain.exception.LaboratoryNotValidException;
import com.sigla.sigla_backend.incident.domain.exception.WorkstationDoesNotBelongToLaboratoryException;
import com.sigla.sigla_backend.incident.domain.exception.WorkstationNotValidException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice(assignableTypes = IncidentController.class)
public class IncidentExceptionHandler {

    @ExceptionHandler(IncidentNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(IncidentNotFoundException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler(IncidentAlreadyExistsException.class)
    public ResponseEntity<ApiErrorResponse> handleConflict(IncidentAlreadyExistsException exception) {
        return build(HttpStatus.CONFLICT, exception.getMessage(), List.of());
    }

    @ExceptionHandler({
            LaboratoryNotValidException.class,
            EquipmentNotValidException.class,
            WorkstationNotValidException.class,
            IncidentTypeNotValidException.class,
            EquipmentDoesNotBelongToLaboratoryException.class,
            WorkstationDoesNotBelongToLaboratoryException.class,
            IncidentSolutionRequiredException.class,
            InvalidIncidentStatusTransitionException.class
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
