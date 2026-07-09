package com.sigla.sigla_backend.inventory.infrastructure.in.web.equipment;

import com.sigla.sigla_backend.inventory.application.equipment.dto.EquipmentResponse;
import com.sigla.sigla_backend.inventory.application.equipment.usecase.CreateEquipmentUseCase;
import com.sigla.sigla_backend.inventory.application.equipment.usecase.DeleteEquipmentUseCase;
import com.sigla.sigla_backend.inventory.application.equipment.usecase.GetEquipmentUseCase;
import com.sigla.sigla_backend.inventory.application.equipment.usecase.ListEquipmentByLaboratoryUseCase;
import com.sigla.sigla_backend.inventory.application.equipment.usecase.ListEquipmentByWorkstationUseCase;
import com.sigla.sigla_backend.inventory.application.equipment.usecase.ListEquipmentUseCase;
import com.sigla.sigla_backend.inventory.application.equipment.usecase.UpdateEquipmentStatusUseCase;
import com.sigla.sigla_backend.inventory.application.equipment.usecase.UpdateEquipmentUseCase;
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
public class EquipmentController {

    private final CreateEquipmentUseCase createUseCase;
    private final GetEquipmentUseCase getUseCase;
    private final ListEquipmentUseCase listUseCase;
    private final ListEquipmentByLaboratoryUseCase listByLaboratoryUseCase;
    private final ListEquipmentByWorkstationUseCase listByWorkstationUseCase;
    private final UpdateEquipmentUseCase updateUseCase;
    private final UpdateEquipmentStatusUseCase updateStatusUseCase;
    private final DeleteEquipmentUseCase deleteUseCase;
    private final EquipmentWebMapper webMapper;

    public EquipmentController(CreateEquipmentUseCase createUseCase,
                               GetEquipmentUseCase getUseCase,
                               ListEquipmentUseCase listUseCase,
                               ListEquipmentByLaboratoryUseCase listByLaboratoryUseCase,
                               ListEquipmentByWorkstationUseCase listByWorkstationUseCase,
                               UpdateEquipmentUseCase updateUseCase,
                               UpdateEquipmentStatusUseCase updateStatusUseCase,
                               DeleteEquipmentUseCase deleteUseCase,
                               EquipmentWebMapper webMapper) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.listUseCase = listUseCase;
        this.listByLaboratoryUseCase = listByLaboratoryUseCase;
        this.listByWorkstationUseCase = listByWorkstationUseCase;
        this.updateUseCase = updateUseCase;
        this.updateStatusUseCase = updateStatusUseCase;
        this.deleteUseCase = deleteUseCase;
        this.webMapper = webMapper;
    }

    @PostMapping("/equipment")
    public ResponseEntity<EquipmentResponse> create(@Valid @RequestBody CreateEquipmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createUseCase.execute(webMapper.toCommand(request)));
    }

    @GetMapping("/equipment")
    public ResponseEntity<List<EquipmentResponse>> list() {
        return ResponseEntity.ok(listUseCase.execute());
    }

    @GetMapping("/equipment/{id}")
    public ResponseEntity<EquipmentResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(getUseCase.execute(id));
    }

    @GetMapping("/laboratories/{laboratoryId}/equipment")
    public ResponseEntity<List<EquipmentResponse>> listByLaboratory(@PathVariable UUID laboratoryId) {
        return ResponseEntity.ok(listByLaboratoryUseCase.execute(laboratoryId));
    }

    @GetMapping("/workstations/{workstationId}/equipment")
    public ResponseEntity<List<EquipmentResponse>> listByWorkstation(@PathVariable UUID workstationId) {
        return ResponseEntity.ok(listByWorkstationUseCase.execute(workstationId));
    }

    @PutMapping("/equipment/{id}")
    public ResponseEntity<EquipmentResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateEquipmentRequest request) {
        return ResponseEntity.ok(updateUseCase.execute(webMapper.toCommand(id, request)));
    }

    @PatchMapping("/equipment/{id}/status")
    public ResponseEntity<EquipmentResponse> updateStatus(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateEquipmentStatusRequest request) {
        return ResponseEntity.ok(updateStatusUseCase.execute(webMapper.toCommand(id, request)));
    }

    @DeleteMapping("/equipment/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteUseCase.execute(id);
        return ResponseEntity.ok("Equipo eliminado correctamente");
    }
}
