package com.sigla.sigla_backend.laboratory.infrastructure.in.web.laboratory;

import com.sigla.sigla_backend.laboratory.application.dto.LaboratoryResponse;
import com.sigla.sigla_backend.laboratory.application.image.dto.LaboratoryImageResponse;
import com.sigla.sigla_backend.laboratory.application.image.usecase.DeleteLaboratoryImageUseCase;
import com.sigla.sigla_backend.laboratory.application.image.usecase.ListLaboratoryImagesUseCase;
import com.sigla.sigla_backend.laboratory.application.image.usecase.SetLaboratoryCoverImageUseCase;
import com.sigla.sigla_backend.laboratory.application.image.usecase.UploadLaboratoryImageUseCase;
import com.sigla.sigla_backend.laboratory.application.usecase.*;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.shared.infrastructure.in.web.MultipartImageMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
    private final UploadLaboratoryImageUseCase uploadImageUseCase;
    private final ListLaboratoryImagesUseCase listImagesUseCase;
    private final DeleteLaboratoryImageUseCase deleteImageUseCase;
    private final SetLaboratoryCoverImageUseCase setCoverImageUseCase;
    private final LaboratoryWebMapper webMapper;

    public LaboratoryController(CreateLaboratoryUseCase createUseCase,
                                GetLaboratoryUseCase getUseCase,
                                ListLaboratoriesUseCase listUseCase,
                                UpdateLaboratoryUseCase updateUseCase,
                                UpdateLaboratoryStatusUseCase updateStatusUseCase,
                                DeleteLaboratoryUseCase deleteUseCase,
                                UploadLaboratoryImageUseCase uploadImageUseCase,
                                ListLaboratoryImagesUseCase listImagesUseCase,
                                DeleteLaboratoryImageUseCase deleteImageUseCase,
                                SetLaboratoryCoverImageUseCase setCoverImageUseCase,
                                LaboratoryWebMapper webMapper) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.listUseCase = listUseCase;
        this.updateUseCase = updateUseCase;
        this.updateStatusUseCase = updateStatusUseCase;
        this.deleteUseCase = deleteUseCase;
        this.uploadImageUseCase = uploadImageUseCase;
        this.listImagesUseCase = listImagesUseCase;
        this.deleteImageUseCase = deleteImageUseCase;
        this.setCoverImageUseCase = setCoverImageUseCase;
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
            @RequestParam(required = false) UUID categoryId,
            @RequestParam(required = false) UUID facultyId) {
        return ResponseEntity.ok(listUseCase.execute(status, categoryId, facultyId));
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

    @PostMapping("/{id}/images")
    public ResponseEntity<LaboratoryImageResponse> uploadImage(
            @PathVariable UUID id,
            @RequestPart("file") MultipartFile file) {
        return ResponseEntity.ok(uploadImageUseCase.execute(id, MultipartImageMapper.toImageUpload(file)));
    }

    @GetMapping("/{id}/images")
    public ResponseEntity<List<LaboratoryImageResponse>> listImages(@PathVariable UUID id) {
        return ResponseEntity.ok(listImagesUseCase.execute(id));
    }

    @DeleteMapping("/{id}/images/{imageId}")
    public ResponseEntity<String> deleteImage(@PathVariable UUID id, @PathVariable UUID imageId) {
        deleteImageUseCase.execute(id, imageId);
        return ResponseEntity.ok("Imagen de laboratorio eliminada correctamente");
    }

    @PatchMapping("/{id}/images/{imageId}/cover")
    public ResponseEntity<List<LaboratoryImageResponse>> setCoverImage(
            @PathVariable UUID id,
            @PathVariable UUID imageId) {
        return ResponseEntity.ok(setCoverImageUseCase.execute(id, imageId));
    }
}
