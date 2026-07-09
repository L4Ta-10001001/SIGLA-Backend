package com.sigla.sigla_backend.dashboard.infrastructure.in.web;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sigla.sigla_backend.dashboard.application.dto.DashboardLayoutResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardMetricsResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardOccupancyItemResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardSessionTodayResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardSummaryResponse;
import com.sigla.sigla_backend.dashboard.application.usecase.GetAcademicProgramMetricsUseCase;
import com.sigla.sigla_backend.dashboard.application.usecase.GetDashboardSummaryUseCase;
import com.sigla.sigla_backend.dashboard.application.usecase.GetLaboratoryLayoutUseCase;
import com.sigla.sigla_backend.dashboard.application.usecase.GetLaboratoryMetricsUseCase;
import com.sigla.sigla_backend.dashboard.application.usecase.GetOccupancyMetricsUseCase;
import com.sigla.sigla_backend.dashboard.application.usecase.ListCurrentLaboratoryOccupancyUseCase;
import com.sigla.sigla_backend.dashboard.application.usecase.ListTodaySessionsUseCase;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    private final GetDashboardSummaryUseCase getDashboardSummaryUseCase;
    private final ListCurrentLaboratoryOccupancyUseCase listCurrentLaboratoryOccupancyUseCase;
    private final ListTodaySessionsUseCase listTodaySessionsUseCase;
    private final GetOccupancyMetricsUseCase getOccupancyMetricsUseCase;
    private final GetLaboratoryMetricsUseCase getLaboratoryMetricsUseCase;
    private final GetAcademicProgramMetricsUseCase getAcademicProgramMetricsUseCase;
    private final GetLaboratoryLayoutUseCase getLaboratoryLayoutUseCase;

    public DashboardController(
            GetDashboardSummaryUseCase getDashboardSummaryUseCase,
            ListCurrentLaboratoryOccupancyUseCase listCurrentLaboratoryOccupancyUseCase,
            ListTodaySessionsUseCase listTodaySessionsUseCase,
            GetOccupancyMetricsUseCase getOccupancyMetricsUseCase,
            GetLaboratoryMetricsUseCase getLaboratoryMetricsUseCase,
            GetAcademicProgramMetricsUseCase getAcademicProgramMetricsUseCase,
            GetLaboratoryLayoutUseCase getLaboratoryLayoutUseCase) {
        this.getDashboardSummaryUseCase = getDashboardSummaryUseCase;
        this.listCurrentLaboratoryOccupancyUseCase = listCurrentLaboratoryOccupancyUseCase;
        this.listTodaySessionsUseCase = listTodaySessionsUseCase;
        this.getOccupancyMetricsUseCase = getOccupancyMetricsUseCase;
        this.getLaboratoryMetricsUseCase = getLaboratoryMetricsUseCase;
        this.getAcademicProgramMetricsUseCase = getAcademicProgramMetricsUseCase;
        this.getLaboratoryLayoutUseCase = getLaboratoryLayoutUseCase;
    }

    @GetMapping("/summary")
    public ResponseEntity<DashboardSummaryResponse> getSummary() {
        return ResponseEntity.ok(getDashboardSummaryUseCase.execute());
    }

    @GetMapping("/laboratories/occupancy")
    public ResponseEntity<List<DashboardOccupancyItemResponse>> getCurrentLaboratoryOccupancy() {
        return ResponseEntity.ok(listCurrentLaboratoryOccupancyUseCase.execute());
    }

    @GetMapping("/sessions/today")
    public ResponseEntity<List<DashboardSessionTodayResponse>> getTodaySessions() {
        return ResponseEntity.ok(listTodaySessionsUseCase.execute());
    }

    @GetMapping("/metrics/occupancy")
    public ResponseEntity<DashboardMetricsResponse> getOccupancyMetrics(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(getOccupancyMetricsUseCase.execute(from, to));
    }

    @GetMapping("/laboratories/{laboratoryId}/metrics")
    public ResponseEntity<DashboardMetricsResponse> getLaboratoryMetrics(
            @PathVariable UUID laboratoryId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(getLaboratoryMetricsUseCase.execute(laboratoryId, from, to));
    }

    @GetMapping("/academic-programs/{academicProgramId}/metrics")
    public ResponseEntity<DashboardMetricsResponse> getAcademicProgramMetrics(
            @PathVariable UUID academicProgramId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(getAcademicProgramMetricsUseCase.execute(academicProgramId, from, to));
    }

    @GetMapping("/laboratories/{laboratoryId}/layout")
    public ResponseEntity<DashboardLayoutResponse> getLaboratoryLayout(@PathVariable UUID laboratoryId) {
        return ResponseEntity.ok(getLaboratoryLayoutUseCase.execute(laboratoryId));
    }
}
