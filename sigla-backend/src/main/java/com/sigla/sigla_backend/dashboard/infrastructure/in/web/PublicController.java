package com.sigla.sigla_backend.dashboard.infrastructure.in.web;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
import com.sigla.sigla_backend.dashboard.application.usecase.ListPublicSessionsTodayUseCase;
import com.sigla.sigla_backend.incident.application.incident.dto.IncidentResponse;
import com.sigla.sigla_backend.laboratory.application.category.dto.LaboratoryCategoryResponse;
import com.sigla.sigla_backend.laboratory.application.category.usecase.ListLaboratoryCategoriesUseCase;

@RestController
@RequestMapping("/api/v1/public")
public class PublicController {

    private final GetPublicLaboratoriesStatusUseCase getPublicLaboratoriesStatusUseCase;
    private final ListPublicSessionsTodayUseCase listPublicSessionsTodayUseCase;
    private final GetPublicLaboratoryInventoryUseCase getPublicLaboratoryInventoryUseCase;
    private final ListPublicActiveIncidentsByLaboratoryUseCase listPublicActiveIncidentsByLaboratoryUseCase;
    private final ListFacultiesUseCase listFacultiesUseCase;
    private final ListSubjectsUseCase listSubjectsUseCase;
    private final ListAcademicProgramsByFacultyUseCase listAcademicProgramsByFacultyUseCase;
    private final ListLaboratoryCategoriesUseCase listLaboratoryCategoriesUseCase;

    public PublicController(
            GetPublicLaboratoriesStatusUseCase getPublicLaboratoriesStatusUseCase,
            ListPublicSessionsTodayUseCase listPublicSessionsTodayUseCase,
            GetPublicLaboratoryInventoryUseCase getPublicLaboratoryInventoryUseCase,
            ListPublicActiveIncidentsByLaboratoryUseCase listPublicActiveIncidentsByLaboratoryUseCase,
            ListFacultiesUseCase listFacultiesUseCase,
            ListSubjectsUseCase listSubjectsUseCase,
            ListAcademicProgramsByFacultyUseCase listAcademicProgramsByFacultyUseCase,
            ListLaboratoryCategoriesUseCase listLaboratoryCategoriesUseCase) {
        this.getPublicLaboratoriesStatusUseCase = getPublicLaboratoriesStatusUseCase;
        this.listPublicSessionsTodayUseCase = listPublicSessionsTodayUseCase;
        this.getPublicLaboratoryInventoryUseCase = getPublicLaboratoryInventoryUseCase;
        this.listPublicActiveIncidentsByLaboratoryUseCase = listPublicActiveIncidentsByLaboratoryUseCase;
        this.listFacultiesUseCase = listFacultiesUseCase;
        this.listSubjectsUseCase = listSubjectsUseCase;
        this.listAcademicProgramsByFacultyUseCase = listAcademicProgramsByFacultyUseCase;
        this.listLaboratoryCategoriesUseCase = listLaboratoryCategoriesUseCase;
    }

    @GetMapping("/laboratories/status")
    public ResponseEntity<List<PublicLaboratoryStatusResponse>> getLaboratoriesStatus() {
        return ResponseEntity.ok(getPublicLaboratoriesStatusUseCase.execute());
    }

    @GetMapping("/sessions/today")
    public ResponseEntity<List<PublicSessionTodayResponse>> getSessionsToday() {
        return ResponseEntity.ok(listPublicSessionsTodayUseCase.execute());
    }

    @GetMapping("/laboratories/{labId}/inventory")
    public ResponseEntity<PublicLaboratoryInventoryResponse> getLaboratoryInventory(@PathVariable UUID labId) {
        return ResponseEntity.ok(getPublicLaboratoryInventoryUseCase.execute(labId));
    }

    @GetMapping("/laboratories/{labId}/incidents")
    public ResponseEntity<List<IncidentResponse>> getLaboratoryActiveIncidents(@PathVariable UUID labId) {
        return ResponseEntity.ok(listPublicActiveIncidentsByLaboratoryUseCase.execute(labId));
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
}
