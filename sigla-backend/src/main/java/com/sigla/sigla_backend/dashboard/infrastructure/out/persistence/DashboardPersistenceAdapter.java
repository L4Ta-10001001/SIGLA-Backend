package com.sigla.sigla_backend.dashboard.infrastructure.out.persistence;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.academic.infrastructure.out.persistence.program.AcademicProgramJpaRepository;
import com.sigla.sigla_backend.academic.infrastructure.out.persistence.subject.SubjectJpaRepository;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardLayoutResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardMetricsResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardOccupancyItemResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardSessionTodayResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardSummaryResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardWorkstationLayoutItemResponse;
import com.sigla.sigla_backend.dashboard.application.dto.LaboratoryStatusCountsResponse;
import com.sigla.sigla_backend.dashboard.application.query.DashboardQueryRepository;
import com.sigla.sigla_backend.dashboard.domain.exception.DashboardResourceNotFoundException;
import com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipment.EquipmentJpaEntity;
import com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipment.EquipmentJpaRepository;
import com.sigla.sigla_backend.inventory.infrastructure.out.persistence.workstation.WorkstationJpaEntity;
import com.sigla.sigla_backend.inventory.infrastructure.out.persistence.workstation.WorkstationJpaRepository;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.laboratory.LaboratoryJpaEntity;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.laboratory.LaboratoryJpaRepository;
import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;
import com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.session.SessionJpaEntity;
import com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.session.SessionJpaRepository;

@Component
public class DashboardPersistenceAdapter implements DashboardQueryRepository {

    private final LaboratoryJpaRepository laboratoryRepository;
    private final SessionJpaRepository sessionRepository;
    private final WorkstationJpaRepository workstationRepository;
    private final EquipmentJpaRepository equipmentRepository;
    private final SubjectJpaRepository subjectRepository;
    private final AcademicProgramJpaRepository academicProgramRepository;

    public DashboardPersistenceAdapter(
            LaboratoryJpaRepository laboratoryRepository,
            SessionJpaRepository sessionRepository,
            WorkstationJpaRepository workstationRepository,
            EquipmentJpaRepository equipmentRepository,
            SubjectJpaRepository subjectRepository,
            AcademicProgramJpaRepository academicProgramRepository) {
        this.laboratoryRepository = laboratoryRepository;
        this.sessionRepository = sessionRepository;
        this.workstationRepository = workstationRepository;
        this.equipmentRepository = equipmentRepository;
        this.subjectRepository = subjectRepository;
        this.academicProgramRepository = academicProgramRepository;
    }

    @Override
    public DashboardSummaryResponse getSummary(LocalDate today) {
        var laboratories = laboratoryRepository.findAll();
        var inProgressLaboratoryIds = getInProgressSessions().stream()
                .map(SessionJpaEntity::getLaboratoryId)
                .collect(Collectors.toSet());

        return new DashboardSummaryResponse(
                Instant.now(),
                new LaboratoryStatusCountsResponse(
                        countLaboratoriesByStatus(laboratories, LaboratoryStatus.ACTIVE),
                        countLaboratoriesByStatus(laboratories, LaboratoryStatus.UNDER_MAINTENANCE),
                        countLaboratoriesByStatus(laboratories, LaboratoryStatus.CLOSED)),
                sessionRepository.findAllByDate(today).size(),
                laboratories.stream().filter(laboratory -> !inProgressLaboratoryIds.contains(laboratory.getId())).count(),
                laboratories.stream().filter(laboratory -> inProgressLaboratoryIds.contains(laboratory.getId())).count());
    }

    @Override
    public List<DashboardOccupancyItemResponse> getCurrentLaboratoryOccupancy() {
        var currentSessionByLaboratoryId = getInProgressSessions().stream()
                .collect(Collectors.toMap(
                        SessionJpaEntity::getLaboratoryId,
                        Function.identity(),
                        this::selectMostRecentSession));

        return laboratoryRepository.findAll().stream()
                .sorted(Comparator.comparing(LaboratoryJpaEntity::getCode))
                .map(laboratory -> toOccupancyItem(laboratory, currentSessionByLaboratoryId.get(laboratory.getId())))
                .toList();
    }

    @Override
    public List<DashboardSessionTodayResponse> getSessionsToday(LocalDate today) {
        return sessionRepository.findAllByDate(today).stream()
                .sorted(Comparator.comparing(SessionJpaEntity::getStartTime))
                .map(this::toSessionTodayResponse)
                .toList();
    }

    @Override
    public DashboardMetricsResponse getOccupancyMetrics(LocalDate from, LocalDate to) {
        return buildMetrics("GENERAL", sessionsBetween(sessionRepository.findAll(), from, to), from, to);
    }

    @Override
    public DashboardMetricsResponse getLaboratoryMetrics(UUID laboratoryId, LocalDate from, LocalDate to) {
        if (!laboratoryRepository.existsById(laboratoryId)) {
            throw new DashboardResourceNotFoundException("El laboratorio solicitado no existe");
        }

        var sessions = sessionsBetween(sessionRepository.findAllByLaboratoryId(laboratoryId), from, to);
        return buildMetrics("LABORATORY:" + laboratoryId, sessions, from, to);
    }

    @Override
    public DashboardMetricsResponse getAcademicProgramMetrics(UUID academicProgramId, LocalDate from, LocalDate to) {
        if (!academicProgramRepository.existsById(academicProgramId)) {
            throw new DashboardResourceNotFoundException("La carrera solicitada no existe");
        }

        var subjectIds = subjectRepository.findAllByAcademicProgramId(academicProgramId).stream()
                .map(subject -> subject.getId())
                .collect(Collectors.toSet());

        var sessions = sessionsBetween(sessionRepository.findAll(), from, to).stream()
                .filter(session -> subjectIds.contains(session.getSubjectId()))
                .toList();

        return buildMetrics("ACADEMIC_PROGRAM:" + academicProgramId, sessions, from, to);
    }

    @Override
    public DashboardLayoutResponse getLaboratoryLayout(UUID laboratoryId) {
        var laboratory = laboratoryRepository.findById(laboratoryId)
                .orElseThrow(() -> new DashboardResourceNotFoundException("El laboratorio solicitado no existe"));

        var equipmentCountByWorkstationId = equipmentRepository.findByLaboratoryId(laboratoryId).stream()
                .map(EquipmentJpaEntity::getWorkstationId)
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        var workstations = workstationRepository.findByLaboratoryId(laboratoryId).stream()
                .sorted(Comparator.comparingInt(WorkstationJpaEntity::getRowNumber)
                        .thenComparingInt(WorkstationJpaEntity::getColumnNumber))
                .map(workstation -> new DashboardWorkstationLayoutItemResponse(
                        workstation.getId(),
                        workstation.getCode(),
                        workstation.getRowNumber(),
                        workstation.getColumnNumber(),
                        workstation.getStatus(),
                        equipmentCountByWorkstationId.getOrDefault(workstation.getId(), 0L)))
                .toList();

        return new DashboardLayoutResponse(
                laboratory.getId(),
                laboratory.getName(),
                laboratory.getCode(),
                workstations.stream().mapToInt(DashboardWorkstationLayoutItemResponse::row).max().orElse(0),
                workstations.stream().mapToInt(DashboardWorkstationLayoutItemResponse::column).max().orElse(0),
                workstations);
    }

    private long countLaboratoriesByStatus(List<LaboratoryJpaEntity> laboratories, LaboratoryStatus status) {
        return laboratories.stream()
                .filter(laboratory -> laboratory.getStatus() == status)
                .count();
    }

    private List<SessionJpaEntity> getInProgressSessions() {
        return sessionRepository.findAll().stream()
                .filter(session -> session.getStatus() == SessionStatus.IN_PROGRESS)
                .toList();
    }

    private DashboardOccupancyItemResponse toOccupancyItem(LaboratoryJpaEntity laboratory, SessionJpaEntity currentSession) {
        if (currentSession == null) {
            return new DashboardOccupancyItemResponse(
                    laboratory.getId(),
                    laboratory.getName(),
                    laboratory.getCode(),
                    null,
                    0,
                    0,
                    0);
        }

        return new DashboardOccupancyItemResponse(
                laboratory.getId(),
                laboratory.getName(),
                laboratory.getCode(),
                currentSession.getId(),
                calculateOccupancyPercent(currentSession.getAttendedStudentCount(), laboratory.getCapacity()),
                currentSession.getRegisteredStudentCount(),
                currentSession.getAttendedStudentCount());
    }

    private DashboardSessionTodayResponse toSessionTodayResponse(SessionJpaEntity session) {
        return new DashboardSessionTodayResponse(
                session.getId(),
                session.getBaseScheduleId(),
                session.getAcademicPeriodId(),
                session.getTeacherId(),
                session.getSubjectId(),
                session.getLaboratoryId(),
                session.getDate(),
                session.getStartTime(),
                session.getEndTime(),
                session.getRegisteredStudentCount(),
                session.getAttendedStudentCount(),
                session.getStatus(),
                session.getTeacherAttendance(),
                session.getCreatedAt(),
                session.getUpdatedAt());
    }

    private DashboardMetricsResponse buildMetrics(
            String scope,
            List<SessionJpaEntity> sessions,
            LocalDate from,
            LocalDate to) {
        var laboratoryById = laboratoryRepository.findAll().stream()
                .collect(Collectors.toMap(LaboratoryJpaEntity::getId, Function.identity()));

        var averageOccupancyPercent = sessions.stream()
                .mapToDouble(session -> {
                    var laboratory = laboratoryById.get(session.getLaboratoryId());
                    if (laboratory == null) {
                        return 0;
                    }
                    return calculateOccupancyPercent(session.getAttendedStudentCount(), laboratory.getCapacity());
                })
                .average()
                .orElse(0);

        return new DashboardMetricsResponse(
                scope,
                Instant.now(),
                from,
                to,
                sessions.size(),
                sessions.stream().filter(session -> session.getStatus() == SessionStatus.FINISHED).count(),
                sessions.stream().filter(session -> session.getStatus() == SessionStatus.CANCELLED).count(),
                round(averageOccupancyPercent),
                round(sessions.stream().mapToInt(SessionJpaEntity::getRegisteredStudentCount).average().orElse(0)),
                round(sessions.stream().mapToInt(SessionJpaEntity::getAttendedStudentCount).average().orElse(0)));
    }

    private List<SessionJpaEntity> sessionsBetween(List<SessionJpaEntity> sessions, LocalDate from, LocalDate to) {
        validateDateRange(from, to);

        return sessions.stream()
                .filter(session -> from == null || !session.getDate().isBefore(from))
                .filter(session -> to == null || !session.getDate().isAfter(to))
                .toList();
    }

    private void validateDateRange(LocalDate from, LocalDate to) {
        if (from != null && to != null && from.isAfter(to)) {
            throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }
    }

    private SessionJpaEntity selectMostRecentSession(SessionJpaEntity first, SessionJpaEntity second) {
        if (first.getDate().isAfter(second.getDate())) {
            return first;
        }

        if (first.getDate().isEqual(second.getDate()) && first.getStartTime().isAfter(second.getStartTime())) {
            return first;
        }

        return second;
    }

    private double calculateOccupancyPercent(int attendedStudentCount, int capacity) {
        if (capacity <= 0) {
            return 0;
        }

        return round((attendedStudentCount * 100.0) / capacity);
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
