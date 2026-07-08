package com.sigla.sigla_backend.scheduling.infrastructure.in.web.session;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sigla.sigla_backend.scheduling.domain.exception.AcademicPeriodNotValidException;
import com.sigla.sigla_backend.scheduling.domain.exception.BaseScheduleDoesNotBelongToAcademicPeriodException;
import com.sigla.sigla_backend.scheduling.domain.exception.BaseScheduleNotFoundException;
import com.sigla.sigla_backend.scheduling.domain.exception.InvalidSessionStatusTransitionException;
import com.sigla.sigla_backend.scheduling.domain.exception.LaboratoryNotActiveException;
import com.sigla.sigla_backend.scheduling.domain.exception.LaboratoryScheduleConflictException;
import com.sigla.sigla_backend.scheduling.domain.exception.SessionLaboratoryConflictException;
import com.sigla.sigla_backend.scheduling.domain.exception.SessionNotFoundException;
import com.sigla.sigla_backend.scheduling.domain.exception.SessionTeacherConflictException;
import com.sigla.sigla_backend.scheduling.domain.exception.SubjectNotValidException;
import com.sigla.sigla_backend.scheduling.domain.exception.TeacherScheduleConflictException;
import com.sigla.sigla_backend.scheduling.domain.exception.TeacherAttendanceNotAllowedForSessionStatusException;
import com.sigla.sigla_backend.scheduling.domain.exception.TeacherSubjectAssignmentRequiredException;

@RestControllerAdvice(assignableTypes = SessionController.class)
public class SessionExceptionHandler {

    @ExceptionHandler({
        SessionNotFoundException.class,
        BaseScheduleNotFoundException.class,
        AcademicPeriodNotValidException.class,
        SubjectNotValidException.class
    })
    public ResponseEntity<ApiErrorResponse> handleNotFound(RuntimeException exception) {
        return build(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler({
        SessionLaboratoryConflictException.class,
        SessionTeacherConflictException.class,
        LaboratoryScheduleConflictException.class,
        TeacherScheduleConflictException.class
    })
    public ResponseEntity<ApiErrorResponse> handleConflict(RuntimeException exception) {
        return build(HttpStatus.CONFLICT, exception.getMessage(), List.of());
    }

    @ExceptionHandler({
        LaboratoryNotActiveException.class,
        TeacherSubjectAssignmentRequiredException.class,
        BaseScheduleDoesNotBelongToAcademicPeriodException.class,
        InvalidSessionStatusTransitionException.class,
        TeacherAttendanceNotAllowedForSessionStatusException.class
    })
    public ResponseEntity<ApiErrorResponse> handleUnprocessable(RuntimeException exception) {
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
