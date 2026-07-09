package com.sigla.sigla_backend.academic.infrastructure.in.web.period;

import java.net.URI;
import java.util.List;
import java.util.UUID;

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

import com.sigla.sigla_backend.academic.application.period.dto.AcademicPeriodResponse;
import com.sigla.sigla_backend.academic.application.period.usecase.ActivateAcademicPeriodUseCase;
import com.sigla.sigla_backend.academic.application.period.usecase.CloseAcademicPeriodUseCase;
import com.sigla.sigla_backend.academic.application.period.usecase.CreateAcademicPeriodUseCase;
import com.sigla.sigla_backend.academic.application.period.usecase.DeleteAcademicPeriodUseCase;
import com.sigla.sigla_backend.academic.application.period.usecase.GetAcademicPeriodUseCase;
import com.sigla.sigla_backend.academic.application.period.usecase.GetActiveAcademicPeriodUseCase;
import com.sigla.sigla_backend.academic.application.period.usecase.ListAcademicPeriodsUseCase;
import com.sigla.sigla_backend.academic.application.period.usecase.UpdateAcademicPeriodUseCase;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/academic-periods")
public class AcademicPeriodController {

    private final CreateAcademicPeriodUseCase createAcademicPeriodUseCase;
    private final GetAcademicPeriodUseCase getAcademicPeriodUseCase;
    private final GetActiveAcademicPeriodUseCase getActiveAcademicPeriodUseCase;
    private final ListAcademicPeriodsUseCase listAcademicPeriodsUseCase;
    private final UpdateAcademicPeriodUseCase updateAcademicPeriodUseCase;
    private final ActivateAcademicPeriodUseCase activateAcademicPeriodUseCase;
    private final CloseAcademicPeriodUseCase closeAcademicPeriodUseCase;
    private final DeleteAcademicPeriodUseCase deleteAcademicPeriodUseCase;

    public AcademicPeriodController(
            CreateAcademicPeriodUseCase createAcademicPeriodUseCase,
            GetAcademicPeriodUseCase getAcademicPeriodUseCase,
            GetActiveAcademicPeriodUseCase getActiveAcademicPeriodUseCase,
            ListAcademicPeriodsUseCase listAcademicPeriodsUseCase,
            UpdateAcademicPeriodUseCase updateAcademicPeriodUseCase,
            ActivateAcademicPeriodUseCase activateAcademicPeriodUseCase,
            CloseAcademicPeriodUseCase closeAcademicPeriodUseCase,
            DeleteAcademicPeriodUseCase deleteAcademicPeriodUseCase) {
        this.createAcademicPeriodUseCase = createAcademicPeriodUseCase;
        this.getAcademicPeriodUseCase = getAcademicPeriodUseCase;
        this.getActiveAcademicPeriodUseCase = getActiveAcademicPeriodUseCase;
        this.listAcademicPeriodsUseCase = listAcademicPeriodsUseCase;
        this.updateAcademicPeriodUseCase = updateAcademicPeriodUseCase;
        this.activateAcademicPeriodUseCase = activateAcademicPeriodUseCase;
        this.closeAcademicPeriodUseCase = closeAcademicPeriodUseCase;
        this.deleteAcademicPeriodUseCase = deleteAcademicPeriodUseCase;
    }

    @PostMapping
    public ResponseEntity<AcademicPeriodResponse> create(@Valid @RequestBody CreateAcademicPeriodRequest request) {
        AcademicPeriodResponse response = createAcademicPeriodUseCase.execute(AcademicPeriodWebMapper.toCommand(request));
        return ResponseEntity
            .created(URI.create("/api/v1/academic-periods/" + response.id()))
            .body(response);
    }

    @GetMapping
    public ResponseEntity<List<AcademicPeriodResponse>> findAll() {
        return ResponseEntity.ok(listAcademicPeriodsUseCase.execute());
    }

    @GetMapping("/active")
    public ResponseEntity<AcademicPeriodResponse> findActive() {
        AcademicPeriodResponse response = getActiveAcademicPeriodUseCase.execute();

        if (response == null) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AcademicPeriodResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(getAcademicPeriodUseCase.execute(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AcademicPeriodResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateAcademicPeriodRequest request) {
        return ResponseEntity.ok(updateAcademicPeriodUseCase.execute(AcademicPeriodWebMapper.toCommand(id, request)));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<AcademicPeriodResponse> activate(@PathVariable UUID id) {
        return ResponseEntity.ok(activateAcademicPeriodUseCase.execute(id));
    }

    @PatchMapping("/{id}/close")
    public ResponseEntity<AcademicPeriodResponse> close(@PathVariable UUID id) {
        return ResponseEntity.ok(closeAcademicPeriodUseCase.execute(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteAcademicPeriodUseCase.execute(id);
        return ResponseEntity.ok("Periodo academico eliminado correctamente");
    }
}
