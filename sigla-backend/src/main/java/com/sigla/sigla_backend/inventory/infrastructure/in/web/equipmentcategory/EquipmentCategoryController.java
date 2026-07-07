package com.sigla.sigla_backend.inventory.infrastructure.in.web.equipmentcategory;

import com.sigla.sigla_backend.inventory.application.equipmentcategory.dto.EquipmentCategoryResponse;
import com.sigla.sigla_backend.inventory.application.equipmentcategory.usecase.CreateEquipmentCategoryUseCase;
import com.sigla.sigla_backend.inventory.application.equipmentcategory.usecase.DeleteEquipmentCategoryUseCase;
import com.sigla.sigla_backend.inventory.application.equipmentcategory.usecase.GetEquipmentCategoryUseCase;
import com.sigla.sigla_backend.inventory.application.equipmentcategory.usecase.ListEquipmentCategoriesUseCase;
import com.sigla.sigla_backend.inventory.application.equipmentcategory.usecase.UpdateEquipmentCategoryUseCase;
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
@RequestMapping("/api/v1/equipment-categories")
public class EquipmentCategoryController {

    private final CreateEquipmentCategoryUseCase createUseCase;
    private final GetEquipmentCategoryUseCase getUseCase;
    private final ListEquipmentCategoriesUseCase listUseCase;
    private final UpdateEquipmentCategoryUseCase updateUseCase;
    private final DeleteEquipmentCategoryUseCase deleteUseCase;
    private final EquipmentCategoryWebMapper webMapper;

    public EquipmentCategoryController(CreateEquipmentCategoryUseCase createUseCase,
                                       GetEquipmentCategoryUseCase getUseCase,
                                       ListEquipmentCategoriesUseCase listUseCase,
                                       UpdateEquipmentCategoryUseCase updateUseCase,
                                       DeleteEquipmentCategoryUseCase deleteUseCase,
                                       EquipmentCategoryWebMapper webMapper) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.listUseCase = listUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.webMapper = webMapper;
    }

    @PostMapping
    public ResponseEntity<EquipmentCategoryResponse> create(
            @Valid @RequestBody CreateEquipmentCategoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createUseCase.execute(webMapper.toCommand(request)));
    }

    @GetMapping
    public ResponseEntity<List<EquipmentCategoryResponse>> list() {
        return ResponseEntity.ok(listUseCase.execute());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipmentCategoryResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(getUseCase.execute(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipmentCategoryResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateEquipmentCategoryRequest request) {
        return ResponseEntity.ok(updateUseCase.execute(webMapper.toCommand(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteUseCase.execute(id);
        return ResponseEntity.ok("Categoria de equipo eliminada correctamente");
    }
}
