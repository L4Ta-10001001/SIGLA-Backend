package com.sigla.sigla_backend.laboratory.infrastructure.in.web.category;

import com.sigla.sigla_backend.laboratory.application.category.dto.LaboratoryCategoryResponse;
import com.sigla.sigla_backend.laboratory.application.category.usecase.CreateLaboratoryCategoryUseCase;
import com.sigla.sigla_backend.laboratory.application.category.usecase.DeleteLaboratoryCategoryUseCase;
import com.sigla.sigla_backend.laboratory.application.category.usecase.GetLaboratoryCategoryUseCase;
import com.sigla.sigla_backend.laboratory.application.category.usecase.ListLaboratoryCategoriesUseCase;
import com.sigla.sigla_backend.laboratory.application.category.usecase.UpdateLaboratoryCategoryUseCase;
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
@RequestMapping("/api/v1/laboratory-categories")
public class LaboratoryCategoryController {

    private final CreateLaboratoryCategoryUseCase createUseCase;
    private final GetLaboratoryCategoryUseCase getUseCase;
    private final ListLaboratoryCategoriesUseCase listUseCase;
    private final UpdateLaboratoryCategoryUseCase updateUseCase;
    private final DeleteLaboratoryCategoryUseCase deleteUseCase;
    private final LaboratoryCategoryWebMapper webMapper;

    public LaboratoryCategoryController(CreateLaboratoryCategoryUseCase createUseCase,
                                        GetLaboratoryCategoryUseCase getUseCase,
                                        ListLaboratoryCategoriesUseCase listUseCase,
                                        UpdateLaboratoryCategoryUseCase updateUseCase,
                                        DeleteLaboratoryCategoryUseCase deleteUseCase,
                                        LaboratoryCategoryWebMapper webMapper) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.listUseCase = listUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.webMapper = webMapper;
    }

    @PostMapping
    public ResponseEntity<LaboratoryCategoryResponse> create(
            @Valid @RequestBody CreateLaboratoryCategoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createUseCase.execute(webMapper.toCommand(request)));
    }

    @GetMapping
    public ResponseEntity<List<LaboratoryCategoryResponse>> list() {
        return ResponseEntity.ok(listUseCase.execute());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LaboratoryCategoryResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(getUseCase.execute(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LaboratoryCategoryResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateLaboratoryCategoryRequest request) {
        return ResponseEntity.ok(updateUseCase.execute(webMapper.toCommand(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteUseCase.execute(id);
        return ResponseEntity.ok("Categoria de laboratorio eliminada correctamente");
    }
}
