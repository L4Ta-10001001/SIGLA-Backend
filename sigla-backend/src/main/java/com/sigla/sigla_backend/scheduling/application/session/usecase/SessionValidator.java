package com.sigla.sigla_backend.scheduling.application.session.usecase;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.domain.exception.AcademicPeriodNotValidException;
import com.sigla.sigla_backend.scheduling.domain.exception.LaboratoryNotActiveException;
import com.sigla.sigla_backend.scheduling.domain.exception.LaboratoryScheduleConflictException;
import com.sigla.sigla_backend.scheduling.domain.exception.SessionLaboratoryConflictException;
import com.sigla.sigla_backend.scheduling.domain.exception.SessionTeacherConflictException;
import com.sigla.sigla_backend.scheduling.domain.exception.SubjectNotValidException;
import com.sigla.sigla_backend.scheduling.domain.exception.TeacherScheduleConflictException;
import com.sigla.sigla_backend.scheduling.domain.exception.TeacherSubjectAssignmentRequiredException;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;
import com.sigla.sigla_backend.scheduling.domain.service.AcademicPeriodChecker;
import com.sigla.sigla_backend.scheduling.domain.service.LaboratoryChecker;
import com.sigla.sigla_backend.scheduling.domain.service.SubjectChecker;
import com.sigla.sigla_backend.scheduling.domain.service.TeacherSubjectAssignmentChecker;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionDate;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;

@Component
public class SessionValidator {

    private final SessionRepository sessionRepository;
    private final BaseScheduleRepository baseScheduleRepository;
    private final AcademicPeriodChecker academicPeriodChecker;
    private final SubjectChecker subjectChecker;
    private final TeacherSubjectAssignmentChecker assignmentChecker;
    private final LaboratoryChecker laboratoryChecker;

    public SessionValidator(
            SessionRepository sessionRepository,
            BaseScheduleRepository baseScheduleRepository,
            AcademicPeriodChecker academicPeriodChecker,
            SubjectChecker subjectChecker,
            TeacherSubjectAssignmentChecker assignmentChecker,
            LaboratoryChecker laboratoryChecker) {
        this.sessionRepository = sessionRepository;
        this.baseScheduleRepository = baseScheduleRepository;
        this.academicPeriodChecker = academicPeriodChecker;
        this.subjectChecker = subjectChecker;
        this.assignmentChecker = assignmentChecker;
        this.laboratoryChecker = laboratoryChecker;
    }

    public void validateForCreate(
            UUID academicPeriodUuid,
            UUID subjectUuid,
            UUID laboratoryUuid,
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId,
            SessionDate sessionDate,
            TimeRange timeRange) {
        validateReferences(academicPeriodUuid, subjectUuid, laboratoryUuid, academicPeriodId, teacherId, subjectId, laboratoryId);
        validateSessionConflicts(teacherId, laboratoryId, sessionDate, timeRange);
        validateBaseScheduleConflicts(academicPeriodId, teacherId, laboratoryId, sessionDate, timeRange);
    }

    public void validateForUpdate(
            UUID academicPeriodUuid,
            UUID subjectUuid,
            UUID laboratoryUuid,
            SessionId sessionId,
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId,
            SessionDate sessionDate,
            TimeRange timeRange) {
        validateReferences(academicPeriodUuid, subjectUuid, laboratoryUuid, academicPeriodId, teacherId, subjectId, laboratoryId);

        if (sessionRepository.existsLaboratoryConflictExcludingId(laboratoryId, sessionDate, timeRange, sessionId)) {
            throw new SessionLaboratoryConflictException();
        }

        if (sessionRepository.existsTeacherConflictExcludingId(teacherId, sessionDate, timeRange, sessionId)) {
            throw new SessionTeacherConflictException();
        }

        validateBaseScheduleConflicts(academicPeriodId, teacherId, laboratoryId, sessionDate, timeRange);
    }

    public void validateForAutomaticGeneration(
            UUID academicPeriodUuid,
            UUID subjectUuid,
            UUID laboratoryUuid,
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId,
            SessionDate sessionDate,
            TimeRange timeRange) {
        validateReferences(academicPeriodUuid, subjectUuid, laboratoryUuid, academicPeriodId, teacherId, subjectId, laboratoryId);
        validateSessionConflicts(teacherId, laboratoryId, sessionDate, timeRange);
    }

    private void validateReferences(
            UUID academicPeriodUuid,
            UUID subjectUuid,
            UUID laboratoryUuid,
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId) {
        if (!academicPeriodChecker.existsAcademicPeriod(academicPeriodId)) {
            throw new AcademicPeriodNotValidException(academicPeriodUuid);
        }

        if (!subjectChecker.existsSubject(subjectId)) {
            throw new SubjectNotValidException(subjectUuid);
        }

        if (!assignmentChecker.existsActiveAssignment(teacherId, subjectId)) {
            throw new TeacherSubjectAssignmentRequiredException();
        }

        if (!laboratoryChecker.existsActiveLaboratory(laboratoryId)) {
            throw new LaboratoryNotActiveException(laboratoryUuid);
        }
    }

    private void validateSessionConflicts(
            TeacherId teacherId,
            LaboratoryId laboratoryId,
            SessionDate sessionDate,
            TimeRange timeRange) {
        if (sessionRepository.existsLaboratoryConflict(laboratoryId, sessionDate, timeRange)) {
            throw new SessionLaboratoryConflictException();
        }

        if (sessionRepository.existsTeacherConflict(teacherId, sessionDate, timeRange)) {
            throw new SessionTeacherConflictException();
        }
    }

    private void validateBaseScheduleConflicts(
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            LaboratoryId laboratoryId,
            SessionDate sessionDate,
            TimeRange timeRange) {
        var weekDay = sessionDate.weekDay();

        if (baseScheduleRepository.existsLaboratoryConflict(academicPeriodId, laboratoryId, weekDay, timeRange)) {
            throw new LaboratoryScheduleConflictException();
        }

        if (baseScheduleRepository.existsTeacherConflict(academicPeriodId, teacherId, weekDay, timeRange)) {
            throw new TeacherScheduleConflictException();
        }
    }
}
