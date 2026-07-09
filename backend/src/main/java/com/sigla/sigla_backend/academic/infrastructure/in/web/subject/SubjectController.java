package com.sigla.sigla_backend.academic.infrastructure.in.web.subject;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sigla.sigla_backend.academic.application.subject.dto.SubjectResponse;
import com.sigla.sigla_backend.academic.application.subject.usecase.CreateSubjectUseCase;
import com.sigla.sigla_backend.academic.application.subject.usecase.DeleteSubjectUseCase;
import com.sigla.sigla_backend.academic.application.subject.usecase.GetSubjectUseCase;
import com.sigla.sigla_backend.academic.application.subject.usecase.ListSubjectsByAcademicProgramUseCase;
import com.sigla.sigla_backend.academic.application.subject.usecase.ListSubjectsUseCase;
import com.sigla.sigla_backend.academic.application.subject.usecase.UpdateSubjectUseCase;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class SubjectController {

    private final CreateSubjectUseCase createSubjectUseCase;
    private final GetSubjectUseCase getSubjectUseCase;
    private final ListSubjectsUseCase listSubjectsUseCase;
    private final ListSubjectsByAcademicProgramUseCase listSubjectsByAcademicProgramUseCase;
    private final UpdateSubjectUseCase updateSubjectUseCase;
    private final DeleteSubjectUseCase deleteSubjectUseCase;

    public SubjectController(
            CreateSubjectUseCase createSubjectUseCase,
            GetSubjectUseCase getSubjectUseCase,
            ListSubjectsUseCase listSubjectsUseCase,
            ListSubjectsByAcademicProgramUseCase listSubjectsByAcademicProgramUseCase,
            UpdateSubjectUseCase updateSubjectUseCase,
            DeleteSubjectUseCase deleteSubjectUseCase) {
        this.createSubjectUseCase = createSubjectUseCase;
        this.getSubjectUseCase = getSubjectUseCase;
        this.listSubjectsUseCase = listSubjectsUseCase;
        this.listSubjectsByAcademicProgramUseCase = listSubjectsByAcademicProgramUseCase;
        this.updateSubjectUseCase = updateSubjectUseCase;
        this.deleteSubjectUseCase = deleteSubjectUseCase;
    }

    @PostMapping("/subjects")
    public ResponseEntity<SubjectResponse> create(@Valid @RequestBody CreateSubjectRequest request) {
        SubjectResponse response = createSubjectUseCase.execute(SubjectWebMapper.toCommand(request));
        return ResponseEntity
            .created(URI.create("/api/v1/subjects/" + response.id()))
            .body(response);
    }

    @GetMapping("/subjects")
    public ResponseEntity<List<SubjectResponse>> findAll() {
        return ResponseEntity.ok(listSubjectsUseCase.execute());
    }

    @GetMapping("/subjects/{id}")
    public ResponseEntity<SubjectResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(getSubjectUseCase.execute(id));
    }

    @GetMapping("/academic-programs/{academicProgramId}/subjects")
    public ResponseEntity<List<SubjectResponse>> findAllByAcademicProgram(@PathVariable UUID academicProgramId) {
        return ResponseEntity.ok(listSubjectsByAcademicProgramUseCase.execute(academicProgramId));
    }

    @PutMapping("/subjects/{id}")
    public ResponseEntity<SubjectResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateSubjectRequest request) {
        return ResponseEntity.ok(updateSubjectUseCase.execute(SubjectWebMapper.toCommand(id, request)));
    }

    @DeleteMapping("/subjects/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteSubjectUseCase.execute(id);
        return ResponseEntity.ok("Materia eliminada correctamente");
    }
}
