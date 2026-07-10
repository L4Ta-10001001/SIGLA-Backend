package com.sigla.sigla_backend.laboratory.infrastructure.in.web.building;

import com.sigla.sigla_backend.laboratory.application.building.dto.BuildingResponse;
import com.sigla.sigla_backend.laboratory.application.building.usecase.CreateBuildingUseCase;
import com.sigla.sigla_backend.laboratory.application.building.usecase.DeleteBuildingUseCase;
import com.sigla.sigla_backend.laboratory.application.building.usecase.GetBuildingUseCase;
import com.sigla.sigla_backend.laboratory.application.building.usecase.ListBuildingsUseCase;
import com.sigla.sigla_backend.laboratory.application.building.usecase.UpdateBuildingUseCase;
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
@RequestMapping("/api/v1/buildings")
public class BuildingController {

    private final CreateBuildingUseCase createUseCase;
    private final GetBuildingUseCase getUseCase;
    private final ListBuildingsUseCase listUseCase;
    private final UpdateBuildingUseCase updateUseCase;
    private final DeleteBuildingUseCase deleteUseCase;
    private final BuildingWebMapper webMapper;

    public BuildingController(CreateBuildingUseCase createUseCase,
                              GetBuildingUseCase getUseCase,
                              ListBuildingsUseCase listUseCase,
                              UpdateBuildingUseCase updateUseCase,
                              DeleteBuildingUseCase deleteUseCase,
                              BuildingWebMapper webMapper) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.listUseCase = listUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.webMapper = webMapper;
    }

    @PostMapping
    public ResponseEntity<BuildingResponse> create(@Valid @RequestBody CreateBuildingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createUseCase.execute(webMapper.toCommand(request)));
    }

    @GetMapping
    public ResponseEntity<List<BuildingResponse>> list() {
        return ResponseEntity.ok(listUseCase.execute());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BuildingResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(getUseCase.execute(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BuildingResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateBuildingRequest request) {
        return ResponseEntity.ok(updateUseCase.execute(webMapper.toCommand(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteUseCase.execute(id);
        return ResponseEntity.ok("Edificio eliminado correctamente");
    }
}
