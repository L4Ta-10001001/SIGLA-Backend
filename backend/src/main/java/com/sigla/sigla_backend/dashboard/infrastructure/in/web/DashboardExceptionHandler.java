package com.sigla.sigla_backend.dashboard.infrastructure.in.web;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sigla.sigla_backend.dashboard.domain.exception.DashboardResourceNotFoundException;

@RestControllerAdvice(assignableTypes = { DashboardController.class, PublicController.class })
public class DashboardExceptionHandler {

    @ExceptionHandler(DashboardResourceNotFoundException.class)
    public ResponseEntity<DashboardErrorResponse> handleNotFound(DashboardResourceNotFoundException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage());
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
