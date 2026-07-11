package com.sigla.sigla_backend.dashboard.infrastructure.in.web;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.sigla.sigla_backend.academic.application.faculty.dto.FacultyResponse;
import com.sigla.sigla_backend.academic.application.faculty.usecase.ListFacultiesUseCase;
import com.sigla.sigla_backend.academic.application.program.dto.AcademicProgramResponse;
import com.sigla.sigla_backend.academic.application.program.usecase.ListAcademicProgramsByFacultyUseCase;
import com.sigla.sigla_backend.academic.application.subject.dto.SubjectResponse;
import com.sigla.sigla_backend.academic.application.subject.usecase.ListSubjectsUseCase;
import com.sigla.sigla_backend.dashboard.application.dto.PublicLaboratoryInventoryResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicLaboratoryStatusResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicSessionTodayResponse;
import com.sigla.sigla_backend.dashboard.application.usecase.GetPublicLaboratoriesStatusUseCase;
import com.sigla.sigla_backend.dashboard.application.usecase.GetPublicLaboratoryInventoryUseCase;
import com.sigla.sigla_backend.dashboard.application.usecase.ListPublicActiveIncidentsByLaboratoryUseCase;
import com.sigla.sigla_backend.dashboard.application.usecase.ListPublicSessionsUseCase;
import com.sigla.sigla_backend.incident.application.incident.command.CreateIncidentCommand;
import com.sigla.sigla_backend.incident.application.incident.dto.IncidentResponse;
import com.sigla.sigla_backend.incident.application.incident.usecase.CreateIncidentUseCase;
import com.sigla.sigla_backend.incident.application.incidentimage.dto.IncidentImageResponse;
import com.sigla.sigla_backend.incident.application.incidentimage.usecase.UploadIncidentImageUseCase;
import com.sigla.sigla_backend.incident.application.incidenttype.dto.IncidentTypeResponse;
import com.sigla.sigla_backend.incident.application.incidenttype.usecase.ListIncidentTypesUseCase;
import com.sigla.sigla_backend.laboratory.application.category.dto.LaboratoryCategoryResponse;
import com.sigla.sigla_backend.laboratory.application.category.usecase.ListLaboratoryCategoriesUseCase;
import com.sigla.sigla_backend.laboratory.application.image.dto.LaboratoryImageResponse;
import com.sigla.sigla_backend.laboratory.application.image.usecase.ListLaboratoryImagesUseCase;
import com.sigla.sigla_backend.shared.application.dto.PagedResponse;
import com.sigla.sigla_backend.shared.infrastructure.in.web.MultipartImageMapper;

@RestController
@RequestMapping("/api/v1/public")
public class PublicController {

    private final GetPublicLaboratoriesStatusUseCase getPublicLaboratoriesStatusUseCase;
    private final ListPublicSessionsUseCase listPublicSessionsUseCase;
    private final GetPublicLaboratoryInventoryUseCase getPublicLaboratoryInventoryUseCase;
    private final ListPublicActiveIncidentsByLaboratoryUseCase listPublicActiveIncidentsByLaboratoryUseCase;
    private final ListFacultiesUseCase listFacultiesUseCase;
    private final ListSubjectsUseCase listSubjectsUseCase;
    private final ListAcademicProgramsByFacultyUseCase listAcademicProgramsByFacultyUseCase;
    private final ListLaboratoryCategoriesUseCase listLaboratoryCategoriesUseCase;
    private final ListLaboratoryImagesUseCase listLaboratoryImagesUseCase;
    private final ListIncidentTypesUseCase listIncidentTypesUseCase;
    private final CreateIncidentUseCase createIncidentUseCase;
    private final UploadIncidentImageUseCase uploadIncidentImageUseCase;

    public PublicController(
            GetPublicLaboratoriesStatusUseCase getPublicLaboratoriesStatusUseCase,
            ListPublicSessionsUseCase listPublicSessionsUseCase,
            GetPublicLaboratoryInventoryUseCase getPublicLaboratoryInventoryUseCase,
            ListPublicActiveIncidentsByLaboratoryUseCase listPublicActiveIncidentsByLaboratoryUseCase,
            ListFacultiesUseCase listFacultiesUseCase,
            ListSubjectsUseCase listSubjectsUseCase,
            ListAcademicProgramsByFacultyUseCase listAcademicProgramsByFacultyUseCase,
            ListLaboratoryCategoriesUseCase listLaboratoryCategoriesUseCase,
            ListLaboratoryImagesUseCase listLaboratoryImagesUseCase,
            ListIncidentTypesUseCase listIncidentTypesUseCase,
            CreateIncidentUseCase createIncidentUseCase,
            UploadIncidentImageUseCase uploadIncidentImageUseCase) {
        this.getPublicLaboratoriesStatusUseCase = getPublicLaboratoriesStatusUseCase;
        this.listPublicSessionsUseCase = listPublicSessionsUseCase;
        this.getPublicLaboratoryInventoryUseCase = getPublicLaboratoryInventoryUseCase;
        this.listPublicActiveIncidentsByLaboratoryUseCase = listPublicActiveIncidentsByLaboratoryUseCase;
        this.listFacultiesUseCase = listFacultiesUseCase;
        this.listSubjectsUseCase = listSubjectsUseCase;
        this.listAcademicProgramsByFacultyUseCase = listAcademicProgramsByFacultyUseCase;
        this.listLaboratoryCategoriesUseCase = listLaboratoryCategoriesUseCase;
        this.listLaboratoryImagesUseCase = listLaboratoryImagesUseCase;
        this.listIncidentTypesUseCase = listIncidentTypesUseCase;
        this.createIncidentUseCase = createIncidentUseCase;
        this.uploadIncidentImageUseCase = uploadIncidentImageUseCase;
    }

    @GetMapping("/laboratories/status")
    public ResponseEntity<PagedResponse<PublicLaboratoryStatusResponse>> getLaboratoriesStatus(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) UUID facultyId,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(getPublicLaboratoriesStatusUseCase.execute(date, page, size, facultyId, search));
    }

    @GetMapping("/sessions")
    public ResponseEntity<List<PublicSessionTodayResponse>> getSessions(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(required = false) LocalTime startTime,
            @RequestParam(required = false) LocalTime endTime,
            @RequestParam(required = false) UUID laboratoryId,
            @RequestParam(required = false) UUID facultyId,
            @RequestParam(required = false) UUID academicProgramId,
            @RequestParam(required = false) String search) {
        return ResponseEntity.ok(listPublicSessionsUseCase.execute(
                date, startTime, endTime, laboratoryId, facultyId, academicProgramId, search));
    }

    @GetMapping("/laboratories/{labId}/inventory")
    public ResponseEntity<PublicLaboratoryInventoryResponse> getLaboratoryInventory(@PathVariable UUID labId) {
        return ResponseEntity.ok(getPublicLaboratoryInventoryUseCase.execute(labId));
    }

    @GetMapping("/laboratories/{labId}/incidents")
    public ResponseEntity<List<IncidentResponse>> getLaboratoryActiveIncidents(@PathVariable UUID labId) {
        return ResponseEntity.ok(listPublicActiveIncidentsByLaboratoryUseCase.execute(labId));
    }

    @PostMapping("/incidents")
    public ResponseEntity<IncidentResponse> createIncident(@Valid @RequestBody PublicCreateIncidentRequest request) {
        var response = createIncidentUseCase.execute(new CreateIncidentCommand(
                request.laboratoryId(),
                request.equipmentId(),
                request.workstationId(),
                request.typeId(),
                "PUB-" + System.currentTimeMillis(),
                request.description(),
                request.severity(),
                request.priority(),
                request.institutionalEmail(),
                request.reportKind()
        ));

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/incidents/{incidentId}/images")
    public ResponseEntity<IncidentImageResponse> uploadIncidentImage(
            @PathVariable UUID incidentId,
            @RequestPart("file") MultipartFile file) {
        var response = uploadIncidentImageUseCase.execute(incidentId, MultipartImageMapper.toImageUpload(file));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/laboratories/{labId}/images")
    public ResponseEntity<List<LaboratoryImageResponse>> getLaboratoryImages(@PathVariable UUID labId) {
        return ResponseEntity.ok(listLaboratoryImagesUseCase.execute(labId));
    }

    @GetMapping("/faculties")
    public ResponseEntity<List<FacultyResponse>> getFaculties() {
        return ResponseEntity.ok(listFacultiesUseCase.execute());
    }

    @GetMapping("/subjects")
    public ResponseEntity<List<SubjectResponse>> getSubjects() {
        return ResponseEntity.ok(listSubjectsUseCase.execute());
    }

    @GetMapping("/faculties/{facultyId}/academic-programs")
    public ResponseEntity<List<AcademicProgramResponse>> getAcademicProgramsByFaculty(@PathVariable UUID facultyId) {
        return ResponseEntity.ok(listAcademicProgramsByFacultyUseCase.execute(facultyId));
    }

    @GetMapping("/laboratory-categories")
    public ResponseEntity<List<LaboratoryCategoryResponse>> getLaboratoryCategories() {
        return ResponseEntity.ok(listLaboratoryCategoriesUseCase.execute());
    }

    @GetMapping("/incident-types")
    public ResponseEntity<List<IncidentTypeResponse>> getIncidentTypes() {
        return ResponseEntity.ok(listIncidentTypesUseCase.execute());
    }
}
