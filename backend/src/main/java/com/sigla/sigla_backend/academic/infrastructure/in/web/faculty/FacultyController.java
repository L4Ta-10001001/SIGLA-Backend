package com.sigla.sigla_backend.academic.infrastructure.in.web.faculty;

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

import com.sigla.sigla_backend.academic.application.faculty.dto.FacultyResponse;
import com.sigla.sigla_backend.academic.application.faculty.usecase.CreateFacultyUseCase;
import com.sigla.sigla_backend.academic.application.faculty.usecase.DeleteFacultyUseCase;
import com.sigla.sigla_backend.academic.application.faculty.usecase.GetFacultyUseCase;
import com.sigla.sigla_backend.academic.application.faculty.usecase.ListFacultiesUseCase;
import com.sigla.sigla_backend.academic.application.faculty.usecase.UpdateFacultyUseCase;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/faculties")
public class FacultyController {

    private final CreateFacultyUseCase createFacultyUseCase;
    private final GetFacultyUseCase getFacultyUseCase;
    private final ListFacultiesUseCase listFacultiesUseCase;
    private final UpdateFacultyUseCase updateFacultyUseCase;
    private final DeleteFacultyUseCase deleteFacultyUseCase;

    public FacultyController(
            CreateFacultyUseCase createFacultyUseCase,
            GetFacultyUseCase getFacultyUseCase,
            ListFacultiesUseCase listFacultiesUseCase,
            UpdateFacultyUseCase updateFacultyUseCase,
            DeleteFacultyUseCase deleteFacultyUseCase) {
        this.createFacultyUseCase = createFacultyUseCase;
        this.getFacultyUseCase = getFacultyUseCase;
        this.listFacultiesUseCase = listFacultiesUseCase;
        this.updateFacultyUseCase = updateFacultyUseCase;
        this.deleteFacultyUseCase = deleteFacultyUseCase;
    }

    @PostMapping
    public ResponseEntity<FacultyResponse> create(@Valid @RequestBody CreateFacultyRequest request) {
        var response = createFacultyUseCase.execute(FacultyWebMapper.toCommand(request));
        return ResponseEntity
            .created(URI.create("/api/v1/faculties/" + response.id()))
            .body(response);
    }

    @GetMapping
    public ResponseEntity<List<FacultyResponse>> findAll() {
        return ResponseEntity.ok(listFacultiesUseCase.execute());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacultyResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(getFacultyUseCase.execute(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FacultyResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateFacultyRequest request) {
        return ResponseEntity.ok(updateFacultyUseCase.execute(FacultyWebMapper.toCommand(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteFacultyUseCase.execute(id);
        return ResponseEntity.ok("Facultad eliminada correctamente");
    }
}
