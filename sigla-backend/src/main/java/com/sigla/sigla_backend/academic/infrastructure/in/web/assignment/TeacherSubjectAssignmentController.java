package com.sigla.sigla_backend.academic.infrastructure.in.web.assignment;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sigla.sigla_backend.academic.application.assignment.dto.TeacherSubjectAssignmentResponse;
import com.sigla.sigla_backend.academic.application.assignment.usecase.ActivateTeacherSubjectAssignmentUseCase;
import com.sigla.sigla_backend.academic.application.assignment.usecase.CreateTeacherSubjectAssignmentUseCase;
import com.sigla.sigla_backend.academic.application.assignment.usecase.DeactivateTeacherSubjectAssignmentUseCase;
import com.sigla.sigla_backend.academic.application.assignment.usecase.DeleteTeacherSubjectAssignmentUseCase;
import com.sigla.sigla_backend.academic.application.assignment.usecase.GetTeacherSubjectAssignmentUseCase;
import com.sigla.sigla_backend.academic.application.assignment.usecase.ListTeacherSubjectAssignmentsBySubjectUseCase;
import com.sigla.sigla_backend.academic.application.assignment.usecase.ListTeacherSubjectAssignmentsByTeacherUseCase;
import com.sigla.sigla_backend.academic.application.assignment.usecase.ListTeacherSubjectAssignmentsUseCase;
import com.sigla.sigla_backend.academic.application.assignment.usecase.UpdateTeacherSubjectAssignmentUseCase;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class TeacherSubjectAssignmentController {

    private final CreateTeacherSubjectAssignmentUseCase createAssignmentUseCase;
    private final GetTeacherSubjectAssignmentUseCase getAssignmentUseCase;
    private final ListTeacherSubjectAssignmentsUseCase listAssignmentsUseCase;
    private final ListTeacherSubjectAssignmentsByTeacherUseCase listAssignmentsByTeacherUseCase;
    private final ListTeacherSubjectAssignmentsBySubjectUseCase listAssignmentsBySubjectUseCase;
    private final UpdateTeacherSubjectAssignmentUseCase updateAssignmentUseCase;
    private final ActivateTeacherSubjectAssignmentUseCase activateAssignmentUseCase;
    private final DeactivateTeacherSubjectAssignmentUseCase deactivateAssignmentUseCase;
    private final DeleteTeacherSubjectAssignmentUseCase deleteAssignmentUseCase;

    public TeacherSubjectAssignmentController(
            CreateTeacherSubjectAssignmentUseCase createAssignmentUseCase,
            GetTeacherSubjectAssignmentUseCase getAssignmentUseCase,
            ListTeacherSubjectAssignmentsUseCase listAssignmentsUseCase,
            ListTeacherSubjectAssignmentsByTeacherUseCase listAssignmentsByTeacherUseCase,
            ListTeacherSubjectAssignmentsBySubjectUseCase listAssignmentsBySubjectUseCase,
            UpdateTeacherSubjectAssignmentUseCase updateAssignmentUseCase,
            ActivateTeacherSubjectAssignmentUseCase activateAssignmentUseCase,
            DeactivateTeacherSubjectAssignmentUseCase deactivateAssignmentUseCase,
            DeleteTeacherSubjectAssignmentUseCase deleteAssignmentUseCase) {
        this.createAssignmentUseCase = createAssignmentUseCase;
        this.getAssignmentUseCase = getAssignmentUseCase;
        this.listAssignmentsUseCase = listAssignmentsUseCase;
        this.listAssignmentsByTeacherUseCase = listAssignmentsByTeacherUseCase;
        this.listAssignmentsBySubjectUseCase = listAssignmentsBySubjectUseCase;
        this.updateAssignmentUseCase = updateAssignmentUseCase;
        this.activateAssignmentUseCase = activateAssignmentUseCase;
        this.deactivateAssignmentUseCase = deactivateAssignmentUseCase;
        this.deleteAssignmentUseCase = deleteAssignmentUseCase;
    }

    @PostMapping("/teacher-subject-assignments")
    public ResponseEntity<TeacherSubjectAssignmentResponse> create(
            @Valid @RequestBody CreateTeacherSubjectAssignmentRequest request) {
        TeacherSubjectAssignmentResponse response = createAssignmentUseCase.execute(
            TeacherSubjectAssignmentWebMapper.toCommand(request)
        );
        return ResponseEntity
            .created(URI.create("/api/v1/teacher-subject-assignments/" + response.id()))
            .body(response);
    }

    @GetMapping("/teacher-subject-assignments")
    public ResponseEntity<List<TeacherSubjectAssignmentResponse>> findAll() {
        return ResponseEntity.ok(listAssignmentsUseCase.execute());
    }

    @GetMapping("/teacher-subject-assignments/{id}")
    public ResponseEntity<TeacherSubjectAssignmentResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(getAssignmentUseCase.execute(id));
    }

    @GetMapping("/users/{teacherId}/subject-assignments")
    public ResponseEntity<List<TeacherSubjectAssignmentResponse>> findAllByTeacher(@PathVariable UUID teacherId) {
        return ResponseEntity.ok(listAssignmentsByTeacherUseCase.execute(teacherId));
    }

    @GetMapping("/subjects/{subjectId}/teacher-assignments")
    public ResponseEntity<List<TeacherSubjectAssignmentResponse>> findAllBySubject(@PathVariable UUID subjectId) {
        return ResponseEntity.ok(listAssignmentsBySubjectUseCase.execute(subjectId));
    }

    @PutMapping("/teacher-subject-assignments/{id}")
    public ResponseEntity<TeacherSubjectAssignmentResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateTeacherSubjectAssignmentRequest request) {
        return ResponseEntity.ok(updateAssignmentUseCase.execute(TeacherSubjectAssignmentWebMapper.toCommand(id, request)));
    }

    @PatchMapping("/teacher-subject-assignments/{id}/activate")
    public ResponseEntity<TeacherSubjectAssignmentResponse> activate(@PathVariable UUID id) {
        return ResponseEntity.ok(activateAssignmentUseCase.execute(id));
    }

    @PatchMapping("/teacher-subject-assignments/{id}/deactivate")
    public ResponseEntity<TeacherSubjectAssignmentResponse> deactivate(@PathVariable UUID id) {
        return ResponseEntity.ok(deactivateAssignmentUseCase.execute(id));
    }

    @DeleteMapping("/teacher-subject-assignments/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteAssignmentUseCase.execute(id);
        return ResponseEntity.ok("Asignacion docente-materia eliminada correctamente");
    }
}
