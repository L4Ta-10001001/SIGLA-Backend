package com.sigla.sigla_backend.laboratory.infrastructure.in.web.laboratory;

import com.sigla.sigla_backend.laboratory.domain.exception.BuildingNotValidException;
import com.sigla.sigla_backend.laboratory.domain.exception.FacultyNotValidException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCategoryNotValidException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryCodeAlreadyExistsException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryFloorNotValidException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryHasEquipmentException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryHasSchedulesException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryHasWorkstationsException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryImageLimitExceededException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryImageNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryNotFoundException;
import com.sigla.sigla_backend.shared.domain.media.ImageStorageException;
import com.sigla.sigla_backend.shared.domain.media.ImageValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice(assignableTypes = LaboratoryController.class)
public class LaboratoryExceptionHandler {

    @ExceptionHandler(LaboratoryNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(LaboratoryNotFoundException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryCodeAlreadyExistsException.class)
    public ResponseEntity<ApiErrorResponse> handleCodeExists(LaboratoryCodeAlreadyExistsException exception) {
        return build(HttpStatus.CONFLICT, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryHasSchedulesException.class)
    public ResponseEntity<ApiErrorResponse> handleHasSchedules(LaboratoryHasSchedulesException exception) {
        return build(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryHasWorkstationsException.class)
    public ResponseEntity<ApiErrorResponse> handleHasWorkstations(LaboratoryHasWorkstationsException exception) {
        return build(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryHasEquipmentException.class)
    public ResponseEntity<ApiErrorResponse> handleHasEquipment(LaboratoryHasEquipmentException exception) {
        return build(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryImageLimitExceededException.class)
    public ResponseEntity<ApiErrorResponse> handleImageLimit(LaboratoryImageLimitExceededException exception) {
        return build(HttpStatus.UNPROCESSABLE_ENTITY, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryImageNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleImageNotFound(LaboratoryImageNotFoundException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler(FacultyNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidFaculty(FacultyNotValidException exception) {
        return build(HttpStatus.BAD_REQUEST, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryCategoryNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidCategory(LaboratoryCategoryNotValidException exception) {
        return build(HttpStatus.BAD_REQUEST, exception.getMessage(), List.of());
    }

    @ExceptionHandler(BuildingNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidBuilding(BuildingNotValidException exception) {
        return build(HttpStatus.BAD_REQUEST, exception.getMessage(), List.of());
    }

    @ExceptionHandler(LaboratoryFloorNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidFloor(LaboratoryFloorNotValidException exception) {
        return build(HttpStatus.BAD_REQUEST, exception.getMessage(), List.of());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiErrorResponse> handleInvalidDomainValue(IllegalArgumentException exception) {
        return build(HttpStatus.BAD_REQUEST, exception.getMessage(), List.of());
    }

    @ExceptionHandler(ImageValidationException.class)
    public ResponseEntity<ApiErrorResponse> handleImageValidation(ImageValidationException exception) {
        return build(HttpStatus.BAD_REQUEST, exception.getMessage(), List.of());
    }

    @ExceptionHandler(ImageStorageException.class)
    public ResponseEntity<ApiErrorResponse> handleImageStorage(ImageStorageException exception) {
        return build(HttpStatus.BAD_GATEWAY, exception.getMessage(), List.of());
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
