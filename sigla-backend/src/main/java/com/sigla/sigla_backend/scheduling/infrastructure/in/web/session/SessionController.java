package com.sigla.sigla_backend.scheduling.infrastructure.in.web.session;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sigla.sigla_backend.scheduling.application.session.dto.SessionResponse;
import com.sigla.sigla_backend.scheduling.application.session.usecase.CancelSessionUseCase;
import com.sigla.sigla_backend.scheduling.application.session.usecase.ChangeSessionStatusUseCase;
import com.sigla.sigla_backend.scheduling.application.session.usecase.CreateManualSessionUseCase;
import com.sigla.sigla_backend.scheduling.application.session.usecase.DeleteSessionUseCase;
import com.sigla.sigla_backend.scheduling.application.session.usecase.GenerateSessionsFromBaseSchedulesUseCase;
import com.sigla.sigla_backend.scheduling.application.session.usecase.GetSessionUseCase;
import com.sigla.sigla_backend.scheduling.application.session.usecase.ListSessionsByDateUseCase;
import com.sigla.sigla_backend.scheduling.application.session.usecase.ListSessionsByLaboratoryUseCase;
import com.sigla.sigla_backend.scheduling.application.session.usecase.ListSessionsUseCase;
import com.sigla.sigla_backend.scheduling.application.session.usecase.RegisterTeacherAttendanceUseCase;
import com.sigla.sigla_backend.scheduling.application.session.usecase.UpdateSessionUseCase;
import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class SessionController {

    private final CreateManualSessionUseCase createManualSessionUseCase;
    private final GenerateSessionsFromBaseSchedulesUseCase generateSessionsFromBaseSchedulesUseCase;
    private final GetSessionUseCase getSessionUseCase;
    private final ListSessionsUseCase listSessionsUseCase;
    private final ListSessionsByDateUseCase listSessionsByDateUseCase;
    private final ListSessionsByLaboratoryUseCase listSessionsByLaboratoryUseCase;
    private final UpdateSessionUseCase updateSessionUseCase;
    private final ChangeSessionStatusUseCase changeSessionStatusUseCase;
    private final CancelSessionUseCase cancelSessionUseCase;
    private final RegisterTeacherAttendanceUseCase registerTeacherAttendanceUseCase;
    private final DeleteSessionUseCase deleteSessionUseCase;

    public SessionController(
            CreateManualSessionUseCase createManualSessionUseCase,
            GenerateSessionsFromBaseSchedulesUseCase generateSessionsFromBaseSchedulesUseCase,
            GetSessionUseCase getSessionUseCase,
            ListSessionsUseCase listSessionsUseCase,
            ListSessionsByDateUseCase listSessionsByDateUseCase,
            ListSessionsByLaboratoryUseCase listSessionsByLaboratoryUseCase,
            UpdateSessionUseCase updateSessionUseCase,
            ChangeSessionStatusUseCase changeSessionStatusUseCase,
            CancelSessionUseCase cancelSessionUseCase,
            RegisterTeacherAttendanceUseCase registerTeacherAttendanceUseCase,
            DeleteSessionUseCase deleteSessionUseCase) {
        this.createManualSessionUseCase = createManualSessionUseCase;
        this.generateSessionsFromBaseSchedulesUseCase = generateSessionsFromBaseSchedulesUseCase;
        this.getSessionUseCase = getSessionUseCase;
        this.listSessionsUseCase = listSessionsUseCase;
        this.listSessionsByDateUseCase = listSessionsByDateUseCase;
        this.listSessionsByLaboratoryUseCase = listSessionsByLaboratoryUseCase;
        this.updateSessionUseCase = updateSessionUseCase;
        this.changeSessionStatusUseCase = changeSessionStatusUseCase;
        this.cancelSessionUseCase = cancelSessionUseCase;
        this.registerTeacherAttendanceUseCase = registerTeacherAttendanceUseCase;
        this.deleteSessionUseCase = deleteSessionUseCase;
    }

    @PostMapping("/sessions")
    public ResponseEntity<SessionResponse> createManual(@Valid @RequestBody CreateManualSessionRequest request) {
        var response = createManualSessionUseCase.execute(SessionWebMapper.toCommand(request));
        return ResponseEntity
                .created(URI.create("/api/v1/sessions/" + response.id()))
                .body(response);
    }

    @PostMapping("/academic-periods/{academicPeriodId}/sessions/generate")
    public ResponseEntity<List<SessionResponse>> generateFromBaseSchedules(@PathVariable UUID academicPeriodId) {
        return ResponseEntity.ok(generateSessionsFromBaseSchedulesUseCase.execute(academicPeriodId));
    }

    @PostMapping("/academic-periods/{academicPeriodId}/sessions/generate-from-base-schedules")
    public ResponseEntity<List<SessionResponse>> generateFromSelectedBaseSchedules(
            @PathVariable UUID academicPeriodId,
            @Valid @RequestBody GenerateSessionsFromBaseSchedulesRequest request) {
        return ResponseEntity.ok(generateSessionsFromBaseSchedulesUseCase.execute(
                SessionWebMapper.toCommand(academicPeriodId, request)
        ));
    }

    @GetMapping("/sessions")
    public ResponseEntity<List<SessionResponse>> findAll(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(required = false) UUID academicPeriodId,
            @RequestParam(required = false) SessionStatus status) {
        if (date != null) {
            return ResponseEntity.ok(listSessionsByDateUseCase.execute(date, academicPeriodId, status));
        }

        return ResponseEntity.ok(listSessionsUseCase.execute(academicPeriodId, status));
    }

    @GetMapping("/sessions/{id}")
    public ResponseEntity<SessionResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(getSessionUseCase.execute(id));
    }

    @GetMapping("/laboratories/{laboratoryId}/sessions")
    public ResponseEntity<List<SessionResponse>> findAllByLaboratory(@PathVariable UUID laboratoryId) {
        return ResponseEntity.ok(listSessionsByLaboratoryUseCase.execute(laboratoryId));
    }

    @PutMapping("/sessions/{id}")
    public ResponseEntity<SessionResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateSessionRequest request) {
        return ResponseEntity.ok(updateSessionUseCase.execute(SessionWebMapper.toCommand(id, request)));
    }

    @PatchMapping("/sessions/{id}/status")
    public ResponseEntity<SessionResponse> changeStatus(
            @PathVariable UUID id,
            @Valid @RequestBody ChangeSessionStatusRequest request) {
        return ResponseEntity.ok(changeSessionStatusUseCase.execute(SessionWebMapper.toCommand(id, request)));
    }

    @PatchMapping("/sessions/{id}/cancel")
    public ResponseEntity<SessionResponse> cancel(@PathVariable UUID id) {
        return ResponseEntity.ok(cancelSessionUseCase.execute(id));
    }

    @PatchMapping("/sessions/{id}/teacher-attendance")
    public ResponseEntity<SessionResponse> registerTeacherAttendance(
            @PathVariable UUID id,
            @Valid @RequestBody RegisterTeacherAttendanceRequest request) {
        return ResponseEntity.ok(registerTeacherAttendanceUseCase.execute(SessionWebMapper.toCommand(id, request)));
    }

    @DeleteMapping("/sessions/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteSessionUseCase.execute(id);
        return ResponseEntity.ok("Sesion eliminada correctamente");
    }
}
