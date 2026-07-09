package com.sigla.sigla_backend.inventory.infrastructure.in.web.installedsoftware;

import com.sigla.sigla_backend.inventory.application.installedsoftware.dto.InstalledSoftwareResponse;
import com.sigla.sigla_backend.inventory.application.installedsoftware.usecase.CreateInstalledSoftwareUseCase;
import com.sigla.sigla_backend.inventory.application.installedsoftware.usecase.DeleteInstalledSoftwareUseCase;
import com.sigla.sigla_backend.inventory.application.installedsoftware.usecase.GetInstalledSoftwareUseCase;
import com.sigla.sigla_backend.inventory.application.installedsoftware.usecase.ListInstalledSoftwareByEquipmentUseCase;
import com.sigla.sigla_backend.inventory.application.installedsoftware.usecase.ListInstalledSoftwareUseCase;
import com.sigla.sigla_backend.inventory.application.installedsoftware.usecase.UpdateInstalledSoftwareUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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
public class InstalledSoftwareController {

    private final CreateInstalledSoftwareUseCase createUseCase;
    private final GetInstalledSoftwareUseCase getUseCase;
    private final ListInstalledSoftwareUseCase listUseCase;
    private final ListInstalledSoftwareByEquipmentUseCase listByEquipmentUseCase;
    private final UpdateInstalledSoftwareUseCase updateUseCase;
    private final DeleteInstalledSoftwareUseCase deleteUseCase;
    private final InstalledSoftwareWebMapper webMapper;

    public InstalledSoftwareController(CreateInstalledSoftwareUseCase createUseCase,
                                       GetInstalledSoftwareUseCase getUseCase,
                                       ListInstalledSoftwareUseCase listUseCase,
                                       ListInstalledSoftwareByEquipmentUseCase listByEquipmentUseCase,
                                       UpdateInstalledSoftwareUseCase updateUseCase,
                                       DeleteInstalledSoftwareUseCase deleteUseCase,
                                       InstalledSoftwareWebMapper webMapper) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.listUseCase = listUseCase;
        this.listByEquipmentUseCase = listByEquipmentUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.webMapper = webMapper;
    }

    @PostMapping("/installed-software")
    public ResponseEntity<InstalledSoftwareResponse> create(
            @Valid @RequestBody CreateInstalledSoftwareRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createUseCase.execute(webMapper.toCommand(request)));
    }

    @GetMapping("/installed-software")
    public ResponseEntity<List<InstalledSoftwareResponse>> list() {
        return ResponseEntity.ok(listUseCase.execute());
    }

    @GetMapping("/installed-software/{id}")
    public ResponseEntity<InstalledSoftwareResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(getUseCase.execute(id));
    }

    @GetMapping("/equipment/{equipmentId}/installed-software")
    public ResponseEntity<List<InstalledSoftwareResponse>> listByEquipment(@PathVariable UUID equipmentId) {
        return ResponseEntity.ok(listByEquipmentUseCase.execute(equipmentId));
    }

    @PutMapping("/installed-software/{id}")
    public ResponseEntity<InstalledSoftwareResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateInstalledSoftwareRequest request) {
        return ResponseEntity.ok(updateUseCase.execute(webMapper.toCommand(id, request)));
    }

    @DeleteMapping("/installed-software/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteUseCase.execute(id);
        return ResponseEntity.ok("Software instalado eliminado correctamente");
    }
}
