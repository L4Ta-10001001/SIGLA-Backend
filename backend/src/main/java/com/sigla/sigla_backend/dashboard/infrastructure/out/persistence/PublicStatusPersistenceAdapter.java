package com.sigla.sigla_backend.dashboard.infrastructure.out.persistence;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.academic.infrastructure.out.persistence.faculty.FacultyJpaEntity;
import com.sigla.sigla_backend.academic.infrastructure.out.persistence.faculty.FacultyJpaRepository;
import com.sigla.sigla_backend.academic.infrastructure.out.persistence.subject.SubjectJpaEntity;
import com.sigla.sigla_backend.academic.infrastructure.out.persistence.subject.SubjectJpaRepository;
import com.sigla.sigla_backend.auth.infrastructure.out.persistence.user.UserJpaEntity;
import com.sigla.sigla_backend.auth.infrastructure.out.persistence.user.UserJpaRepository;
import com.sigla.sigla_backend.auth.infrastructure.out.persistence.userimage.UserImageJpaEntity;
import com.sigla.sigla_backend.auth.infrastructure.out.persistence.userimage.UserImageJpaRepository;
import com.sigla.sigla_backend.dashboard.application.dto.PublicCurrentSessionResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicEquipmentItemResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicIncidentSummaryResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicInstalledSoftwareResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicInventorySummaryResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicLaboratoryInventoryResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicLaboratoryStatusResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicNextSessionResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicSessionTodayResponse;
import com.sigla.sigla_backend.dashboard.application.dto.PublicWorkstationItemResponse;
import com.sigla.sigla_backend.dashboard.application.query.PublicStatusQueryRepository;
import com.sigla.sigla_backend.dashboard.domain.exception.DashboardResourceNotFoundException;
import com.sigla.sigla_backend.incident.domain.model.Incident;
import com.sigla.sigla_backend.incident.domain.model.IncidentSeverity;
import com.sigla.sigla_backend.incident.domain.model.IncidentStatus;
import com.sigla.sigla_backend.incident.domain.repository.IncidentRepository;
import com.sigla.sigla_backend.inventory.domain.model.EquipmentStatus;
import com.sigla.sigla_backend.inventory.domain.model.WorkstationStatus;
import com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipment.EquipmentJpaEntity;
import com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipment.EquipmentJpaRepository;
import com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipmentcategory.EquipmentCategoryJpaEntity;
import com.sigla.sigla_backend.inventory.infrastructure.out.persistence.equipmentcategory.EquipmentCategoryJpaRepository;
import com.sigla.sigla_backend.inventory.infrastructure.out.persistence.installedsoftware.InstalledSoftwareJpaRepository;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.image.LaboratoryImageJpaEntity;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.image.LaboratoryImageJpaRepository;
import com.sigla.sigla_backend.inventory.infrastructure.out.persistence.workstation.WorkstationJpaEntity;
import com.sigla.sigla_backend.inventory.infrastructure.out.persistence.workstation.WorkstationJpaRepository;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.building.BuildingJpaEntity;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.building.BuildingJpaRepository;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.category.LaboratoryCategoryJpaEntity;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.category.LaboratoryCategoryJpaRepository;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.laboratory.LaboratoryJpaEntity;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.laboratory.LaboratoryJpaRepository;
import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;
import com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.session.SessionJpaEntity;
import com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.session.SessionJpaRepository;
import com.sigla.sigla_backend.shared.application.dto.PagedResponse;

@Component
public class PublicStatusPersistenceAdapter implements PublicStatusQueryRepository {

    private final LaboratoryJpaRepository laboratoryRepository;
    private final SessionJpaRepository sessionRepository;
    private final WorkstationJpaRepository workstationRepository;
    private final EquipmentJpaRepository equipmentRepository;
    private final IncidentRepository incidentRepository;
    private final SubjectJpaRepository subjectRepository;
    private final UserJpaRepository userRepository;
    private final UserImageJpaRepository userImageRepository;
    private final FacultyJpaRepository facultyRepository;
    private final LaboratoryCategoryJpaRepository laboratoryCategoryRepository;
    private final BuildingJpaRepository buildingRepository;
    private final EquipmentCategoryJpaRepository equipmentCategoryRepository;
    private final InstalledSoftwareJpaRepository installedSoftwareRepository;
    private final LaboratoryImageJpaRepository laboratoryImageRepository;

    public PublicStatusPersistenceAdapter(
            LaboratoryJpaRepository laboratoryRepository,
            SessionJpaRepository sessionRepository,
            WorkstationJpaRepository workstationRepository,
            EquipmentJpaRepository equipmentRepository,
            IncidentRepository incidentRepository,
            SubjectJpaRepository subjectRepository,
            UserJpaRepository userRepository,
            UserImageJpaRepository userImageRepository,
            FacultyJpaRepository facultyRepository,
            LaboratoryCategoryJpaRepository laboratoryCategoryRepository,
            BuildingJpaRepository buildingRepository,
            EquipmentCategoryJpaRepository equipmentCategoryRepository,
            InstalledSoftwareJpaRepository installedSoftwareRepository,
            LaboratoryImageJpaRepository laboratoryImageRepository) {
        this.laboratoryRepository = laboratoryRepository;
        this.sessionRepository = sessionRepository;
        this.workstationRepository = workstationRepository;
        this.equipmentRepository = equipmentRepository;
        this.incidentRepository = incidentRepository;
        this.subjectRepository = subjectRepository;
        this.userRepository = userRepository;
        this.userImageRepository = userImageRepository;
        this.facultyRepository = facultyRepository;
        this.laboratoryCategoryRepository = laboratoryCategoryRepository;
        this.buildingRepository = buildingRepository;
        this.installedSoftwareRepository = installedSoftwareRepository;
        this.equipmentCategoryRepository = equipmentCategoryRepository;
        this.laboratoryImageRepository = laboratoryImageRepository;
    }

    @Override
    public PagedResponse<PublicLaboratoryStatusResponse> getLaboratoriesStatus(
            LocalDate today, LocalTime now, int page, int size, UUID facultyId, String search) {
        var searchTerm = search == null || search.isBlank() ? null : search.trim().toLowerCase();

        var filteredLaboratories = laboratoryRepository.findAll().stream()
                .filter(laboratory -> facultyId == null || facultyId.equals(laboratory.getFacultyId()))
                .filter(laboratory -> searchTerm == null
                        || laboratory.getName().toLowerCase().contains(searchTerm)
                        || laboratory.getCode().toLowerCase().contains(searchTerm))
                .sorted(Comparator.comparing(LaboratoryJpaEntity::getCode))
                .toList();

        var totalElements = filteredLaboratories.size();
        var totalPages = size <= 0 ? 0 : (int) Math.ceil((double) totalElements / size);
        var fromIndex = Math.min(page * size, totalElements);
        var toIndex = Math.min(fromIndex + size, totalElements);
        var pageOfLaboratories = filteredLaboratories.subList(fromIndex, toIndex);

        var laboratoryIdsInPage = pageOfLaboratories.stream().map(LaboratoryJpaEntity::getId).collect(Collectors.toSet());
        var sessionsByLaboratoryId = sessionRepository.findAllByDate(today).stream()
                .filter(session -> laboratoryIdsInPage.contains(session.getLaboratoryId()))
                .collect(Collectors.groupingBy(SessionJpaEntity::getLaboratoryId));
        var workstationsByLaboratoryId = workstationRepository.findAll().stream()
                .filter(workstation -> laboratoryIdsInPage.contains(workstation.getLaboratoryId()))
                .collect(Collectors.groupingBy(WorkstationJpaEntity::getLaboratoryId));
        var incidentsByLaboratoryId = incidentRepository.findAll().stream()
                .filter(incident -> laboratoryIdsInPage.contains(incident.laboratoryId().value()))
                .collect(Collectors.groupingBy(incident -> incident.laboratoryId().value()));
        var subjectNameById = subjectNameById();
        var teacherNameById = teacherNameById();
        var teacherImageUrlById = teacherImageUrlById();
        var facultyNameById = facultyNameById();
        var categoryNameById = categoryNameById();
        var buildingNameById = buildingNameById();
        var coverImageUrlByLaboratoryId = laboratoryImageRepository.findAll().stream()
                .filter(image -> laboratoryIdsInPage.contains(image.getLaboratoryId()))
                .collect(Collectors.groupingBy(
                        LaboratoryImageJpaEntity::getLaboratoryId,
                        Collectors.collectingAndThen(Collectors.toList(), this::pickCoverUrl)));

        var content = pageOfLaboratories.stream()
                .map(laboratory -> toLaboratoryStatus(
                        laboratory,
                        sessionsByLaboratoryId.getOrDefault(laboratory.getId(), List.of()),
                        workstationsByLaboratoryId.getOrDefault(laboratory.getId(), List.of()),
                        incidentsByLaboratoryId.getOrDefault(laboratory.getId(), List.of()),
                        subjectNameById,
                        teacherNameById,
                        teacherImageUrlById,
                        facultyNameById.get(laboratory.getFacultyId()),
                        categoryNameById.get(laboratory.getCategoryId()),
                        laboratory.getBuildingId() == null ? null : buildingNameById.get(laboratory.getBuildingId()),
                        coverImageUrlByLaboratoryId.get(laboratory.getId()),
                        now))
                .toList();

        return new PagedResponse<>(content, page, size, totalElements, totalPages);
    }

    @Override
    public List<PublicSessionTodayResponse> getSessions(
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            UUID laboratoryId,
            UUID facultyId,
            UUID academicProgramId,
            String search) {
        var laboratoryById = laboratoryRepository.findAll().stream()
                .collect(Collectors.toMap(LaboratoryJpaEntity::getId, Function.identity()));
        var subjectById = subjectRepository.findAll().stream()
                .collect(Collectors.toMap(SubjectJpaEntity::getId, Function.identity()));
        var subjectNameById = subjectNameById();
        var teacherNameById = teacherNameById();
        var teacherImageUrlById = teacherImageUrlById();
        var searchTerm = search == null || search.isBlank() ? null : search.trim().toLowerCase();

        var sessions = date != null ? sessionRepository.findAllByDate(date) : sessionRepository.findAll();

        return sessions.stream()
                .filter(session -> startTime == null || session.getEndTime().isAfter(startTime))
                .filter(session -> endTime == null || session.getStartTime().isBefore(endTime))
                .filter(session -> laboratoryId == null || session.getLaboratoryId().equals(laboratoryId))
                .filter(session -> facultyId == null || matchesFaculty(laboratoryById.get(session.getLaboratoryId()), facultyId))
                .filter(session -> academicProgramId == null
                        || matchesAcademicProgram(subjectById.get(session.getSubjectId()), academicProgramId))
                .filter(session -> searchTerm == null
                        || matchesSearch(laboratoryById.get(session.getLaboratoryId()), subjectById.get(session.getSubjectId()), searchTerm))
                .sorted(Comparator.comparing(SessionJpaEntity::getStartTime))
                .map(session -> {
                    var laboratory = laboratoryById.get(session.getLaboratoryId());
                    return new PublicSessionTodayResponse(
                            session.getId(),
                            session.getSubjectId(),
                            session.getLaboratoryId(),
                            session.getTeacherId(),
                            subjectNameById.get(session.getSubjectId()),
                            teacherNameById.get(session.getTeacherId()),
                            teacherImageUrlById.get(session.getTeacherId()),
                            laboratory == null ? null : laboratory.getName(),
                            laboratory == null ? null : laboratory.getCode(),
                            laboratory == null ? null : laboratory.getCapacity(),
                            session.getStartTime(),
                            session.getEndTime(),
                            session.getRegisteredStudentCount(),
                            session.getStatus());
                })
                .toList();
    }

    private boolean matchesFaculty(LaboratoryJpaEntity laboratory, UUID facultyId) {
        return laboratory != null && facultyId.equals(laboratory.getFacultyId());
    }

    private boolean matchesAcademicProgram(SubjectJpaEntity subject, UUID academicProgramId) {
        return subject != null && academicProgramId.equals(subject.getAcademicProgramId());
    }

    private boolean matchesSearch(LaboratoryJpaEntity laboratory, SubjectJpaEntity subject, String searchTerm) {
        if (laboratory != null
                && (laboratory.getName().toLowerCase().contains(searchTerm)
                        || laboratory.getCode().toLowerCase().contains(searchTerm))) {
            return true;
        }
        return subject != null && subject.getName().toLowerCase().contains(searchTerm);
    }

    @Override
    public PublicLaboratoryInventoryResponse getLaboratoryInventory(UUID laboratoryId) {
        if (!laboratoryRepository.existsById(laboratoryId)) {
            throw new DashboardResourceNotFoundException("El laboratorio solicitado no existe");
        }

        var allEquipment = equipmentRepository.findByLaboratoryId(laboratoryId);
        var equipmentByWorkstationId = allEquipment.stream()
                .filter(equipment -> equipment.getWorkstationId() != null)
                .collect(Collectors.toMap(EquipmentJpaEntity::getWorkstationId, Function.identity()));

        var workstations = workstationRepository.findByLaboratoryId(laboratoryId).stream()
                .sorted(Comparator.comparingInt(WorkstationJpaEntity::getRowNumber)
                        .thenComparingInt(WorkstationJpaEntity::getColumnNumber))
                .toList();

        var devices = allEquipment.stream()
                .filter(equipment -> equipment.getWorkstationId() == null)
                .toList();

        var equipmentCategoryNameById = equipmentCategoryNameById();

        return new PublicLaboratoryInventoryResponse(
                laboratoryId,
                workstations.size(),
                countByStatus(workstations, WorkstationJpaEntity::getStatus, WorkstationStatus.ACTIVE),
                countByStatus(workstations, WorkstationJpaEntity::getStatus, WorkstationStatus.UNDER_MAINTENANCE),
                countByStatus(workstations, WorkstationJpaEntity::getStatus, WorkstationStatus.INACTIVE),
                allEquipment.size(),
                countByStatus(allEquipment, EquipmentJpaEntity::getStatus, EquipmentStatus.ACTIVE),
                countByStatus(allEquipment, EquipmentJpaEntity::getStatus, EquipmentStatus.UNDER_MAINTENANCE),
                workstations.stream()
                        .map(workstation -> toWorkstationItem(
                                workstation, equipmentByWorkstationId.get(workstation.getId()), equipmentCategoryNameById))
                        .toList(),
                devices.stream().map(equipment -> toEquipmentItem(equipment, equipmentCategoryNameById)).toList());
    }

    private PublicLaboratoryStatusResponse toLaboratoryStatus(
            LaboratoryJpaEntity laboratory,
            List<SessionJpaEntity> todaySessions,
            List<WorkstationJpaEntity> workstations,
            List<Incident> incidents,
            Map<UUID, String> subjectNameById,
            Map<UUID, String> teacherNameById,
            Map<UUID, String> teacherImageUrlById,
            String facultyName,
            String categoryName,
            String buildingName,
            String coverImageUrl,
            LocalTime now) {

        var currentSession = resolveCurrentSession(laboratory, todaySessions, now);
        var nextSession = resolveNextSession(todaySessions, currentSession, now);

        return new PublicLaboratoryStatusResponse(
                laboratory.getId(),
                laboratory.getFacultyId(),
                facultyName,
                laboratory.getCategoryId(),
                categoryName,
                laboratory.getCode(),
                laboratory.getName(),
                laboratory.getCapacity(),
                laboratory.getStatus(),
                buildingName,
                laboratory.getFloor(),
                laboratory.getLocationDescription(),
                coverImageUrl,
                currentSession == null ? null
                        : toCurrentSessionResponse(currentSession, subjectNameById, teacherNameById, teacherImageUrlById),
                nextSession == null ? null
                        : toNextSessionResponse(nextSession, subjectNameById, teacherNameById, teacherImageUrlById),
                workstations.isEmpty() ? null : toInventorySummary(workstations),
                incidents.isEmpty() ? PublicIncidentSummaryResponse.empty() : toIncidentSummary(incidents));
    }

    /** Cover photo: the image explicitly marked as cover, or the earliest uploaded one. */
    private String pickCoverUrl(List<LaboratoryImageJpaEntity> images) {
        return images.stream()
                .sorted(Comparator.comparing(LaboratoryImageJpaEntity::isCover).reversed()
                        .thenComparing(LaboratoryImageJpaEntity::getCreatedAt))
                .map(LaboratoryImageJpaEntity::getPublicUrl)
                .findFirst()
                .orElse(null);
    }

    private SessionJpaEntity resolveCurrentSession(
            LaboratoryJpaEntity laboratory, List<SessionJpaEntity> todaySessions, LocalTime now) {
        // "now" is only supplied when the requested date is today; for any other
        // date there is no live "in progress" concept to compute.
        if (now == null) {
            return null;
        }
        if (laboratory.getStatus() == LaboratoryStatus.UNDER_MAINTENANCE
                || laboratory.getStatus() == LaboratoryStatus.CLOSED) {
            return null;
        }

        return todaySessions.stream()
                .filter(session -> session.getStatus() != SessionStatus.CANCELLED)
                .filter(session -> session.getStatus() == SessionStatus.IN_PROGRESS
                        || (!now.isBefore(session.getStartTime()) && now.isBefore(session.getEndTime())))
                .min(Comparator.comparing(SessionJpaEntity::getStartTime))
                .orElse(null);
    }

    private SessionJpaEntity resolveNextSession(
            List<SessionJpaEntity> todaySessions, SessionJpaEntity currentSession, LocalTime now) {
        if (now == null) {
            return null;
        }
        return todaySessions.stream()
                .filter(session -> session.getStatus() == SessionStatus.SCHEDULED)
                .filter(session -> session.getStartTime().isAfter(now))
                .filter(session -> currentSession == null || !session.getId().equals(currentSession.getId()))
                .min(Comparator.comparing(SessionJpaEntity::getStartTime))
                .orElse(null);
    }

    private PublicCurrentSessionResponse toCurrentSessionResponse(
            SessionJpaEntity session,
            Map<UUID, String> subjectNameById,
            Map<UUID, String> teacherNameById,
            Map<UUID, String> teacherImageUrlById) {
        return new PublicCurrentSessionResponse(
                session.getSubjectId(),
                subjectNameById.get(session.getSubjectId()),
                session.getTeacherId(),
                teacherNameById.get(session.getTeacherId()),
                teacherImageUrlById.get(session.getTeacherId()),
                session.getStartTime(),
                session.getEndTime(),
                session.getRegisteredStudentCount(),
                session.getAttendedStudentCount(),
                session.getStatus(),
                session.getTeacherAttendance());
    }

    private PublicNextSessionResponse toNextSessionResponse(
            SessionJpaEntity session,
            Map<UUID, String> subjectNameById,
            Map<UUID, String> teacherNameById,
            Map<UUID, String> teacherImageUrlById) {
        return new PublicNextSessionResponse(
                session.getSubjectId(),
                subjectNameById.get(session.getSubjectId()),
                session.getTeacherId(),
                teacherNameById.get(session.getTeacherId()),
                teacherImageUrlById.get(session.getTeacherId()),
                session.getStartTime(),
                session.getEndTime());
    }

    private PublicInventorySummaryResponse toInventorySummary(List<WorkstationJpaEntity> workstations) {
        return new PublicInventorySummaryResponse(
                workstations.size(),
                countByStatus(workstations, WorkstationJpaEntity::getStatus, WorkstationStatus.ACTIVE),
                countByStatus(workstations, WorkstationJpaEntity::getStatus, WorkstationStatus.UNDER_MAINTENANCE),
                countByStatus(workstations, WorkstationJpaEntity::getStatus, WorkstationStatus.INACTIVE));
    }

    private PublicIncidentSummaryResponse toIncidentSummary(List<Incident> incidents) {
        long open = incidents.stream().filter(incident -> incident.status() == IncidentStatus.OPEN).count();
        long inProgress = incidents.stream().filter(incident -> incident.status() == IncidentStatus.IN_PROGRESS).count();
        long critical = incidents.stream()
                .filter(incident -> incident.severity() == IncidentSeverity.CRITICAL)
                .filter(incident -> incident.status() == IncidentStatus.OPEN || incident.status() == IncidentStatus.IN_PROGRESS)
                .count();
        return new PublicIncidentSummaryResponse(open, critical, inProgress);
    }

    private PublicWorkstationItemResponse toWorkstationItem(
            WorkstationJpaEntity workstation, EquipmentJpaEntity equipment, Map<UUID, String> equipmentCategoryNameById) {
        return new PublicWorkstationItemResponse(
                workstation.getId(),
                workstation.getLaboratoryId(),
                workstation.getCode(),
                workstation.getRowNumber(),
                workstation.getColumnNumber(),
                workstation.getStatus(),
                equipment == null ? null : toEquipmentItem(equipment, equipmentCategoryNameById));
    }

    private PublicEquipmentItemResponse toEquipmentItem(EquipmentJpaEntity equipment, Map<UUID, String> equipmentCategoryNameById) {
        var installedSoftware = installedSoftwareRepository.findByEquipmentId(equipment.getId()).stream()
                .map(software -> new PublicInstalledSoftwareResponse(software.getName(), software.getVersion()))
                .toList();
        return new PublicEquipmentItemResponse(
                equipment.getId(),
                equipment.getLaboratoryId(),
                equipment.getWorkstationId(),
                equipment.getCategoryId(),
                equipmentCategoryNameById.get(equipment.getCategoryId()),
                equipment.getCode(),
                equipment.getName(),
                equipment.getStatus(),
                installedSoftware);
    }

    private Map<UUID, String> equipmentCategoryNameById() {
        return equipmentCategoryRepository.findAll().stream()
                .collect(Collectors.toMap(EquipmentCategoryJpaEntity::getId, EquipmentCategoryJpaEntity::getName));
    }

    private <T, S> int countByStatus(List<T> items, Function<T, S> statusExtractor, S status) {
        return (int) items.stream().filter(item -> statusExtractor.apply(item) == status).count();
    }

    private Map<UUID, String> subjectNameById() {
        return subjectRepository.findAll().stream()
                .collect(Collectors.toMap(SubjectJpaEntity::getId, SubjectJpaEntity::getName));
    }

    private Map<UUID, String> teacherNameById() {
        return userRepository.findAll().stream()
                .collect(Collectors.toMap(UserJpaEntity::getId,
                        user -> user.getFirstName() + " " + user.getLastName()));
    }

    private Map<UUID, String> teacherImageUrlById() {
        return userImageRepository.findAll().stream()
                .collect(Collectors.toMap(UserImageJpaEntity::getUserId, UserImageJpaEntity::getPublicUrl));
    }

    private Map<UUID, String> facultyNameById() {
        return facultyRepository.findAll().stream()
                .collect(Collectors.toMap(FacultyJpaEntity::getId, FacultyJpaEntity::getName));
    }

    private Map<UUID, String> categoryNameById() {
        return laboratoryCategoryRepository.findAll().stream()
                .collect(Collectors.toMap(LaboratoryCategoryJpaEntity::getId, LaboratoryCategoryJpaEntity::getName));
    }

    private Map<UUID, String> buildingNameById() {
        return buildingRepository.findAll().stream()
                .collect(Collectors.toMap(BuildingJpaEntity::getId, BuildingJpaEntity::getName));
    }
}
