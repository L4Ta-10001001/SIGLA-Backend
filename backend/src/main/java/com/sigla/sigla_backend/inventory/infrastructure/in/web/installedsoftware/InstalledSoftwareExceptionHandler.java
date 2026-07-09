package com.sigla.sigla_backend.inventory.infrastructure.in.web.installedsoftware;

import com.sigla.sigla_backend.inventory.domain.exception.EquipmentNotComputerException;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentNotValidException;
import com.sigla.sigla_backend.inventory.domain.exception.InstalledSoftwareNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice(assignableTypes = InstalledSoftwareController.class)
public class InstalledSoftwareExceptionHandler {

    @ExceptionHandler(InstalledSoftwareNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(InstalledSoftwareNotFoundException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler({
            EquipmentNotValidException.class,
            EquipmentNotComputerException.class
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
