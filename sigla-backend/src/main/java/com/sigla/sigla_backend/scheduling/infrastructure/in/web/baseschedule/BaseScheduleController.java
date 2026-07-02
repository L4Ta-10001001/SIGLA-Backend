package com.sigla.sigla_backend.scheduling.infrastructure.in.web.baseschedule;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sigla.sigla_backend.scheduling.application.baseschedule.dto.BaseScheduleResponse;
import com.sigla.sigla_backend.scheduling.application.baseschedule.usecase.CreateBaseScheduleUseCase;
import com.sigla.sigla_backend.scheduling.application.baseschedule.usecase.DeleteBaseScheduleUseCase;
import com.sigla.sigla_backend.scheduling.application.baseschedule.usecase.GetBaseScheduleUseCase;
import com.sigla.sigla_backend.scheduling.application.baseschedule.usecase.ListBaseSchedulesByAcademicPeriodUseCase;
import com.sigla.sigla_backend.scheduling.application.baseschedule.usecase.ListBaseSchedulesByLaboratoryUseCase;
import com.sigla.sigla_backend.scheduling.application.baseschedule.usecase.ListBaseSchedulesByTeacherUseCase;
import com.sigla.sigla_backend.scheduling.application.baseschedule.usecase.ListBaseSchedulesUseCase;
import com.sigla.sigla_backend.scheduling.application.baseschedule.usecase.UpdateBaseScheduleUseCase;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1")
public class BaseScheduleController {

    private final CreateBaseScheduleUseCase createBaseScheduleUseCase;
    private final GetBaseScheduleUseCase getBaseScheduleUseCase;
    private final ListBaseSchedulesUseCase listBaseSchedulesUseCase;
    private final ListBaseSchedulesByAcademicPeriodUseCase listByAcademicPeriodUseCase;
    private final ListBaseSchedulesByTeacherUseCase listByTeacherUseCase;
    private final ListBaseSchedulesByLaboratoryUseCase listByLaboratoryUseCase;
    private final UpdateBaseScheduleUseCase updateBaseScheduleUseCase;
    private final DeleteBaseScheduleUseCase deleteBaseScheduleUseCase;

    public BaseScheduleController(
            CreateBaseScheduleUseCase createBaseScheduleUseCase,
            GetBaseScheduleUseCase getBaseScheduleUseCase,
            ListBaseSchedulesUseCase listBaseSchedulesUseCase,
            ListBaseSchedulesByAcademicPeriodUseCase listByAcademicPeriodUseCase,
            ListBaseSchedulesByTeacherUseCase listByTeacherUseCase,
            ListBaseSchedulesByLaboratoryUseCase listByLaboratoryUseCase,
            UpdateBaseScheduleUseCase updateBaseScheduleUseCase,
            DeleteBaseScheduleUseCase deleteBaseScheduleUseCase) {
        this.createBaseScheduleUseCase = createBaseScheduleUseCase;
        this.getBaseScheduleUseCase = getBaseScheduleUseCase;
        this.listBaseSchedulesUseCase = listBaseSchedulesUseCase;
        this.listByAcademicPeriodUseCase = listByAcademicPeriodUseCase;
        this.listByTeacherUseCase = listByTeacherUseCase;
        this.listByLaboratoryUseCase = listByLaboratoryUseCase;
        this.updateBaseScheduleUseCase = updateBaseScheduleUseCase;
        this.deleteBaseScheduleUseCase = deleteBaseScheduleUseCase;
    }

    @PostMapping("/base-schedules")
    public ResponseEntity<BaseScheduleResponse> create(@Valid @RequestBody CreateBaseScheduleRequest request) {
        BaseScheduleResponse response = createBaseScheduleUseCase.execute(BaseScheduleWebMapper.toCommand(request));
        return ResponseEntity
            .created(URI.create("/api/v1/base-schedules/" + response.id()))
            .body(response);
    }

    @GetMapping("/base-schedules")
    public ResponseEntity<List<BaseScheduleResponse>> findAll() {
        return ResponseEntity.ok(listBaseSchedulesUseCase.execute());
    }

    @GetMapping("/base-schedules/{id}")
    public ResponseEntity<BaseScheduleResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(getBaseScheduleUseCase.execute(id));
    }

    @GetMapping("/academic-periods/{academicPeriodId}/base-schedules")
    public ResponseEntity<List<BaseScheduleResponse>> findAllByAcademicPeriod(@PathVariable UUID academicPeriodId) {
        return ResponseEntity.ok(listByAcademicPeriodUseCase.execute(academicPeriodId));
    }

    @GetMapping("/users/{teacherId}/base-schedules")
    public ResponseEntity<List<BaseScheduleResponse>> findAllByTeacher(@PathVariable UUID teacherId) {
        return ResponseEntity.ok(listByTeacherUseCase.execute(teacherId));
    }

    @GetMapping("/laboratories/{laboratoryId}/base-schedules")
    public ResponseEntity<List<BaseScheduleResponse>> findAllByLaboratory(@PathVariable UUID laboratoryId) {
        return ResponseEntity.ok(listByLaboratoryUseCase.execute(laboratoryId));
    }

    @PutMapping("/base-schedules/{id}")
    public ResponseEntity<BaseScheduleResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateBaseScheduleRequest request) {
        return ResponseEntity.ok(updateBaseScheduleUseCase.execute(BaseScheduleWebMapper.toCommand(id, request)));
    }

    @DeleteMapping("/base-schedules/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteBaseScheduleUseCase.execute(id);
        return ResponseEntity.ok("Horario base eliminado correctamente");
    }
}
