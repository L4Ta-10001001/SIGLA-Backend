package com.sigla.sigla_backend.incident.infrastructure.in.web.incidenttype;

import com.sigla.sigla_backend.incident.application.incidenttype.dto.IncidentTypeResponse;
import com.sigla.sigla_backend.incident.application.incidenttype.usecase.CreateIncidentTypeUseCase;
import com.sigla.sigla_backend.incident.application.incidenttype.usecase.DeleteIncidentTypeUseCase;
import com.sigla.sigla_backend.incident.application.incidenttype.usecase.GetIncidentTypeUseCase;
import com.sigla.sigla_backend.incident.application.incidenttype.usecase.ListIncidentTypesUseCase;
import com.sigla.sigla_backend.incident.application.incidenttype.usecase.UpdateIncidentTypeUseCase;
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
@RequestMapping("/api/v1/incident-types")
public class IncidentTypeController {

    private final CreateIncidentTypeUseCase createUseCase;
    private final GetIncidentTypeUseCase getUseCase;
    private final ListIncidentTypesUseCase listUseCase;
    private final UpdateIncidentTypeUseCase updateUseCase;
    private final DeleteIncidentTypeUseCase deleteUseCase;
    private final IncidentTypeWebMapper webMapper;

    public IncidentTypeController(CreateIncidentTypeUseCase createUseCase,
                                  GetIncidentTypeUseCase getUseCase,
                                  ListIncidentTypesUseCase listUseCase,
                                  UpdateIncidentTypeUseCase updateUseCase,
                                  DeleteIncidentTypeUseCase deleteUseCase,
                                  IncidentTypeWebMapper webMapper) {
        this.createUseCase = createUseCase;
        this.getUseCase = getUseCase;
        this.listUseCase = listUseCase;
        this.updateUseCase = updateUseCase;
        this.deleteUseCase = deleteUseCase;
        this.webMapper = webMapper;
    }

    @PostMapping
    public ResponseEntity<IncidentTypeResponse> create(
            @Valid @RequestBody CreateIncidentTypeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createUseCase.execute(webMapper.toCommand(request)));
    }

    @GetMapping
    public ResponseEntity<List<IncidentTypeResponse>> list() {
        return ResponseEntity.ok(listUseCase.execute());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IncidentTypeResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(getUseCase.execute(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IncidentTypeResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateIncidentTypeRequest request) {
        return ResponseEntity.ok(updateUseCase.execute(webMapper.toCommand(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteUseCase.execute(id);
        return ResponseEntity.ok("Tipo de incidencia eliminado correctamente");
    }
}
