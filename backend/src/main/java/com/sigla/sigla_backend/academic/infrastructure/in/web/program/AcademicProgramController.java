package com.sigla.sigla_backend.academic.infrastructure.in.web.program;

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

import com.sigla.sigla_backend.academic.application.program.dto.AcademicProgramResponse;
import com.sigla.sigla_backend.academic.application.program.usecase.CreateAcademicProgramUseCase;
import com.sigla.sigla_backend.academic.application.program.usecase.DeleteAcademicProgramUseCase;
import com.sigla.sigla_backend.academic.application.program.usecase.GetAcademicProgramUseCase;
import com.sigla.sigla_backend.academic.application.program.usecase.ListAcademicProgramsByFacultyUseCase;
import com.sigla.sigla_backend.academic.application.program.usecase.ListAcademicProgramsUseCase;
import com.sigla.sigla_backend.academic.application.program.usecase.UpdateAcademicProgramUseCase;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class AcademicProgramController {

    private final CreateAcademicProgramUseCase createAcademicProgramUseCase;
    private final GetAcademicProgramUseCase getAcademicProgramUseCase;
    private final ListAcademicProgramsUseCase listAcademicProgramsUseCase;
    private final ListAcademicProgramsByFacultyUseCase listAcademicProgramsByFacultyUseCase;
    private final UpdateAcademicProgramUseCase updateAcademicProgramUseCase;
    private final DeleteAcademicProgramUseCase deleteAcademicProgramUseCase;

    public AcademicProgramController(
            CreateAcademicProgramUseCase createAcademicProgramUseCase,
            GetAcademicProgramUseCase getAcademicProgramUseCase,
            ListAcademicProgramsUseCase listAcademicProgramsUseCase,
            ListAcademicProgramsByFacultyUseCase listAcademicProgramsByFacultyUseCase,
            UpdateAcademicProgramUseCase updateAcademicProgramUseCase,
            DeleteAcademicProgramUseCase deleteAcademicProgramUseCase) {
        this.createAcademicProgramUseCase = createAcademicProgramUseCase;
        this.getAcademicProgramUseCase = getAcademicProgramUseCase;
        this.listAcademicProgramsUseCase = listAcademicProgramsUseCase;
        this.listAcademicProgramsByFacultyUseCase = listAcademicProgramsByFacultyUseCase;
        this.updateAcademicProgramUseCase = updateAcademicProgramUseCase;
        this.deleteAcademicProgramUseCase = deleteAcademicProgramUseCase;
    }

    @PostMapping("/academic-programs")
    public ResponseEntity<AcademicProgramResponse> create(@Valid @RequestBody CreateAcademicProgramRequest request) {
        AcademicProgramResponse response = createAcademicProgramUseCase.execute(AcademicProgramWebMapper.toCommand(request));
        return ResponseEntity
            .created(URI.create("/api/v1/academic-programs/" + response.id()))
            .body(response);
    }

    @GetMapping("/academic-programs")
    public ResponseEntity<List<AcademicProgramResponse>> findAll() {
        return ResponseEntity.ok(listAcademicProgramsUseCase.execute());
    }

    @GetMapping("/academic-programs/{id}")
    public ResponseEntity<AcademicProgramResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(getAcademicProgramUseCase.execute(id));
    }

    @GetMapping("/faculties/{facultyId}/academic-programs")
    public ResponseEntity<List<AcademicProgramResponse>> findAllByFaculty(@PathVariable UUID facultyId) {
        return ResponseEntity.ok(listAcademicProgramsByFacultyUseCase.execute(facultyId));
    }

    @PutMapping("/academic-programs/{id}")
    public ResponseEntity<AcademicProgramResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateAcademicProgramRequest request) {
        return ResponseEntity.ok(updateAcademicProgramUseCase.execute(AcademicProgramWebMapper.toCommand(id, request)));
    }

    @DeleteMapping("/academic-programs/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteAcademicProgramUseCase.execute(id);
        return ResponseEntity.ok("Carrera eliminada correctamente");
    }
}
