package com.sigla.sigla_backend.laboratory.infrastructure.in.web.laboratory;

import com.sigla.sigla_backend.laboratory.application.dto.LaboratoryResponse;
import com.sigla.sigla_backend.laboratory.application.usecase.*;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryType;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/laboratories")
public class LaboratoryController {

    private final CreateLaboratoryUseCase createUseCase;
    private final GetLaboratoryUseCase getUseCase;
    private final ListLaboratoriesUseCase listUseCase;
    private final UpdateLaboratoryUseCase updateUseCase;
    private final UpdateLaboratoryStatusUseCase updateStatusUseCase;
    private final DeleteLaboratoryUseCase deleteUseCase;
    private final LaboratoryWebMapper webMapper;

    public LaboratoryController(CreateLaboratoryUseCase createUseCase,
                                GetLaboratoryUseCase getUseCase,
                                ListLaboratoriesUseCase listUseCase,
                                UpdateLaboratoryUseCase updateUseCase,
                                UpdateLaboratoryStatusUseCase updateStatusUseCase,
                                DeleteLaboratoryUseCase deleteUseCase,
                                LaboratoryWebMapper webMapper) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.listUseCase = listUseCase;
        this.updateUseCase = updateUseCase;
        this.updateStatusUseCase = updateStatusUseCase;
        this.deleteUseCase = deleteUseCase;
        this.webMapper = webMapper;
    }

    @PostMapping
    public ResponseEntity<LaboratoryResponse> create(
            @Valid @RequestBody CreateLaboratoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createUseCase.execute(webMapper.toCommand(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LaboratoryResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(getUseCase.execute(id));
    }

    @GetMapping
    public ResponseEntity<List<LaboratoryResponse>> list(
            @RequestParam(required = false) LaboratoryStatus status,
            @RequestParam(required = false) LaboratoryType type,
            @RequestParam(required = false) UUID facultyId) {
        return ResponseEntity.ok(listUseCase.execute(status, type, facultyId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LaboratoryResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateLaboratoryRequest request) {
        return ResponseEntity.ok(updateUseCase.execute(webMapper.toCommand(id, request)));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<LaboratoryResponse> updateStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateLaboratoryStatusRequest request) {
        return ResponseEntity.ok(updateStatusUseCase.execute(webMapper.toCommand(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteUseCase.execute(id);
        return ResponseEntity.ok("Laboratorio eliminado correctamente");
    }
}
