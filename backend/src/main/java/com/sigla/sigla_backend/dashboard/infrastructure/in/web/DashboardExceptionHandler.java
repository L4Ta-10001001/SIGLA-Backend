package com.sigla.sigla_backend.dashboard.infrastructure.in.web;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sigla.sigla_backend.dashboard.domain.exception.DashboardResourceNotFoundException;
import com.sigla.sigla_backend.incident.domain.exception.IncidentImageLimitExceededException;
import com.sigla.sigla_backend.incident.domain.exception.IncidentNotFoundException;
import com.sigla.sigla_backend.shared.domain.media.ImageStorageException;
import com.sigla.sigla_backend.shared.domain.media.ImageValidationException;

@RestControllerAdvice(assignableTypes = { DashboardController.class, PublicController.class })
public class DashboardExceptionHandler {

    @ExceptionHandler(DashboardResourceNotFoundException.class)
    public ResponseEntity<DashboardErrorResponse> handleNotFound(DashboardResourceNotFoundException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(IncidentNotFoundException.class)
    public ResponseEntity<DashboardErrorResponse> handleIncidentNotFound(IncidentNotFoundException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(IncidentImageLimitExceededException.class)
    public ResponseEntity<DashboardErrorResponse> handleImageLimit(IncidentImageLimitExceededException exception) {
        return build(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(ImageValidationException.class)
    public ResponseEntity<DashboardErrorResponse> handleImageValidation(ImageValidationException exception) {
        return build(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

    @ExceptionHandler(ImageStorageException.class)
    public ResponseEntity<DashboardErrorResponse> handleImageStorage(ImageStorageException exception) {
        return build(HttpStatus.BAD_GATEWAY, exception.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<DashboardErrorResponse> handleIllegalArgument(IllegalArgumentException exception) {
        return build(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

    private ResponseEntity<DashboardErrorResponse> build(HttpStatus status, String message) {
        return ResponseEntity.status(status)
                .body(new DashboardErrorResponse(
                        Instant.now(),
                        status.value(),
                        status.getReasonPhrase(),
                        message,
                        List.of(message)));
    }

    private record DashboardErrorResponse(
            Instant timestamp,
            int status,
            String error,
            String message,
            List<String> details) {
    }
}
