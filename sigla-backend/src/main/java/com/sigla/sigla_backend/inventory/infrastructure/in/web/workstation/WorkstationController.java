package com.sigla.sigla_backend.inventory.infrastructure.in.web.workstation;

import com.sigla.sigla_backend.inventory.application.workstation.dto.WorkstationResponse;
import com.sigla.sigla_backend.inventory.application.workstation.usecase.CreateWorkstationUseCase;
import com.sigla.sigla_backend.inventory.application.workstation.usecase.DeleteWorkstationUseCase;
import com.sigla.sigla_backend.inventory.application.workstation.usecase.GetWorkstationUseCase;
import com.sigla.sigla_backend.inventory.application.workstation.usecase.ListWorkstationsByLaboratoryUseCase;
import com.sigla.sigla_backend.inventory.application.workstation.usecase.ListWorkstationsUseCase;
import com.sigla.sigla_backend.inventory.application.workstation.usecase.UpdateWorkstationStatusUseCase;
import com.sigla.sigla_backend.inventory.application.workstation.usecase.UpdateWorkstationUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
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

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class WorkstationController {

    private final CreateWorkstationUseCase createUseCase;
    private final GetWorkstationUseCase getUseCase;
    private final ListWorkstationsUseCase listUseCase;
    private final ListWorkstationsByLaboratoryUseCase listByLaboratoryUseCase;
    private final UpdateWorkstationUseCase updateUseCase;
    private final UpdateWorkstationStatusUseCase updateStatusUseCase;
    private final DeleteWorkstationUseCase deleteUseCase;
    private final WorkstationWebMapper webMapper;

    public WorkstationController(CreateWorkstationUseCase createUseCase,
                                 GetWorkstationUseCase getUseCase,
                                 ListWorkstationsUseCase listUseCase,
                                 ListWorkstationsByLaboratoryUseCase listByLaboratoryUseCase,
                                 UpdateWorkstationUseCase updateUseCase,
                                 UpdateWorkstationStatusUseCase updateStatusUseCase,
                                 DeleteWorkstationUseCase deleteUseCase,
                                 WorkstationWebMapper webMapper) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.listUseCase = listUseCase;
        this.listByLaboratoryUseCase = listByLaboratoryUseCase;
        this.updateUseCase = updateUseCase;
        this.updateStatusUseCase = updateStatusUseCase;
        this.deleteUseCase = deleteUseCase;
        this.webMapper = webMapper;
    }

    @PostMapping("/workstations")
    public ResponseEntity<WorkstationResponse> create(@Valid @RequestBody CreateWorkstationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createUseCase.execute(webMapper.toCommand(request)));
    }

    @GetMapping("/workstations")
    public ResponseEntity<List<WorkstationResponse>> list() {
        return ResponseEntity.ok(listUseCase.execute());
    }

    @GetMapping("/workstations/{id}")
    public ResponseEntity<WorkstationResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(getUseCase.execute(id));
    }

    @GetMapping("/laboratories/{laboratoryId}/workstations")
    public ResponseEntity<List<WorkstationResponse>> listByLaboratory(@PathVariable UUID laboratoryId) {
        return ResponseEntity.ok(listByLaboratoryUseCase.execute(laboratoryId));
    }

    @PutMapping("/workstations/{id}")
    public ResponseEntity<WorkstationResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateWorkstationRequest request) {
        return ResponseEntity.ok(updateUseCase.execute(webMapper.toCommand(id, request)));
    }

    @PatchMapping("/workstations/{id}/status")
    public ResponseEntity<WorkstationResponse> updateStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateWorkstationStatusRequest request) {
        return ResponseEntity.ok(updateStatusUseCase.execute(webMapper.toCommand(id, request)));
    }

    @DeleteMapping("/workstations/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteUseCase.execute(id);
        return ResponseEntity.ok("Puesto de trabajo eliminado correctamente");
    }
}
