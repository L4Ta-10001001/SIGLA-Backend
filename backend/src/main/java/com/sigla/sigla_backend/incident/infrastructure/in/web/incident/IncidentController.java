package com.sigla.sigla_backend.incident.infrastructure.in.web.incident;

import com.sigla.sigla_backend.incident.application.incident.dto.IncidentResponse;
import com.sigla.sigla_backend.incident.application.incident.usecase.ChangeIncidentStatusUseCase;
import com.sigla.sigla_backend.incident.application.incident.usecase.CreateIncidentUseCase;
import com.sigla.sigla_backend.incident.application.incident.usecase.GetIncidentUseCase;
import com.sigla.sigla_backend.incident.application.incident.usecase.ListIncidentsByLaboratoryUseCase;
import com.sigla.sigla_backend.incident.application.incident.usecase.ListIncidentsUseCase;
import com.sigla.sigla_backend.incident.application.incident.usecase.UpdateIncidentUseCase;
import com.sigla.sigla_backend.incident.application.incidentimage.dto.IncidentImageResponse;
import com.sigla.sigla_backend.incident.application.incidentimage.usecase.DeleteIncidentImageUseCase;
import com.sigla.sigla_backend.incident.application.incidentimage.usecase.ListIncidentImagesUseCase;
import com.sigla.sigla_backend.incident.application.incidentimage.usecase.UploadIncidentImageUseCase;
import com.sigla.sigla_backend.incident.domain.model.IncidentPriority;
import com.sigla.sigla_backend.incident.domain.model.IncidentStatus;
import com.sigla.sigla_backend.shared.infrastructure.in.web.MultipartImageMapper;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class IncidentController {

    private final CreateIncidentUseCase createUseCase;
    private final GetIncidentUseCase getUseCase;
    private final ListIncidentsUseCase listUseCase;
    private final ListIncidentsByLaboratoryUseCase listByLaboratoryUseCase;
    private final UpdateIncidentUseCase updateUseCase;
    private final ChangeIncidentStatusUseCase changeStatusUseCase;
    private final UploadIncidentImageUseCase uploadImageUseCase;
    private final ListIncidentImagesUseCase listImagesUseCase;
    private final DeleteIncidentImageUseCase deleteImageUseCase;
    private final IncidentWebMapper webMapper;

    public IncidentController(CreateIncidentUseCase createUseCase,
                              GetIncidentUseCase getUseCase,
                              ListIncidentsUseCase listUseCase,
                              ListIncidentsByLaboratoryUseCase listByLaboratoryUseCase,
                              UpdateIncidentUseCase updateUseCase,
                              ChangeIncidentStatusUseCase changeStatusUseCase,
                              UploadIncidentImageUseCase uploadImageUseCase,
                              ListIncidentImagesUseCase listImagesUseCase,
                              DeleteIncidentImageUseCase deleteImageUseCase,
                              IncidentWebMapper webMapper) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.listUseCase = listUseCase;
        this.listByLaboratoryUseCase = listByLaboratoryUseCase;
        this.updateUseCase = updateUseCase;
        this.changeStatusUseCase = changeStatusUseCase;
        this.uploadImageUseCase = uploadImageUseCase;
        this.listImagesUseCase = listImagesUseCase;
        this.deleteImageUseCase = deleteImageUseCase;
        this.webMapper = webMapper;
    }

    @PostMapping("/incidents")
    public ResponseEntity<IncidentResponse> create(@Valid @RequestBody CreateIncidentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createUseCase.execute(webMapper.toCommand(request)));
    }

    @GetMapping("/incidents")
    public ResponseEntity<List<IncidentResponse>> list(
            @RequestParam(required = false) IncidentStatus status,
            @RequestParam(required = false) IncidentPriority priority) {
        return ResponseEntity.ok(listUseCase.execute(status, priority));
    }

    @GetMapping("/incidents/{id}")
    public ResponseEntity<IncidentResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(getUseCase.execute(id));
    }

    @GetMapping("/laboratories/{laboratoryId}/incidents")
    public ResponseEntity<List<IncidentResponse>> listByLaboratory(@PathVariable UUID laboratoryId) {
        return ResponseEntity.ok(listByLaboratoryUseCase.execute(laboratoryId));
    }

    @PutMapping("/incidents/{id}")
    public ResponseEntity<IncidentResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateIncidentRequest request) {
        return ResponseEntity.ok(updateUseCase.execute(webMapper.toCommand(id, request)));
    }

    @PatchMapping("/incidents/{id}/status")
    public ResponseEntity<IncidentResponse> changeStatus(
            @PathVariable UUID id,
            @Valid @RequestBody ChangeIncidentStatusRequest request) {
        return ResponseEntity.ok(changeStatusUseCase.execute(webMapper.toCommand(id, request)));
    }

    @PostMapping("/incidents/{id}/images")
    public ResponseEntity<IncidentImageResponse> uploadImage(
            @PathVariable UUID id,
            @RequestPart("file") MultipartFile file) {
        return ResponseEntity.ok(uploadImageUseCase.execute(id, MultipartImageMapper.toImageUpload(file)));
    }

    @GetMapping("/incidents/{id}/images")
    public ResponseEntity<List<IncidentImageResponse>> listImages(@PathVariable UUID id) {
        return ResponseEntity.ok(listImagesUseCase.execute(id));
    }

    @DeleteMapping("/incidents/{id}/images/{imageId}")
    public ResponseEntity<String> deleteImage(@PathVariable UUID id, @PathVariable UUID imageId) {
        deleteImageUseCase.execute(id, imageId);
        return ResponseEntity.ok("Imagen de incidencia eliminada correctamente");
    }
}
