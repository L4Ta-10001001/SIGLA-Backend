package com.sigla.sigla_backend.scheduling.application.baseschedule.usecase;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.academic.domain.exception.AcademicPeriodNotFoundException;
import com.sigla.sigla_backend.academic.domain.exception.SubjectNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.AcademicPeriodRepository;
import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;
import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.domain.exception.LaboratoryNotActiveException;
import com.sigla.sigla_backend.scheduling.domain.exception.LaboratoryScheduleConflictException;
import com.sigla.sigla_backend.scheduling.domain.exception.TeacherScheduleConflictException;
import com.sigla.sigla_backend.scheduling.domain.exception.TeacherSubjectAssignmentRequiredException;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;
import com.sigla.sigla_backend.scheduling.domain.service.LaboratoryChecker;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;
import com.sigla.sigla_backend.scheduling.domain.valueobject.WeekDay;

@Component
public class BaseScheduleValidator {

    private final BaseScheduleRepository baseScheduleRepository;
    private final AcademicPeriodRepository academicPeriodRepository;
    private final SubjectRepository subjectRepository;
    private final TeacherSubjectAssignmentRepository assignmentRepository;
    private final LaboratoryChecker laboratoryChecker;

    public BaseScheduleValidator(
            BaseScheduleRepository baseScheduleRepository,
            AcademicPeriodRepository academicPeriodRepository,
            SubjectRepository subjectRepository,
            TeacherSubjectAssignmentRepository assignmentRepository,
            LaboratoryChecker laboratoryChecker) {
        this.baseScheduleRepository = baseScheduleRepository;
        this.academicPeriodRepository = academicPeriodRepository;
        this.subjectRepository = subjectRepository;
        this.assignmentRepository = assignmentRepository;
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
            WeekDay weekDay,
            TimeRange timeRange) {
        validateReferences(academicPeriodUuid, subjectUuid, laboratoryUuid, academicPeriodId, teacherId, subjectId, laboratoryId);

        if (baseScheduleRepository.existsLaboratoryConflict(academicPeriodId, laboratoryId, weekDay, timeRange)) {
            throw new LaboratoryScheduleConflictException();
        }

        if (baseScheduleRepository.existsTeacherConflict(academicPeriodId, teacherId, weekDay, timeRange)) {
            throw new TeacherScheduleConflictException();
        }
    }

    public void validateForUpdate(
            UUID academicPeriodUuid,
            UUID subjectUuid,
            UUID laboratoryUuid,
            BaseScheduleId baseScheduleId,
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId,
            WeekDay weekDay,
            TimeRange timeRange) {
        validateReferences(academicPeriodUuid, subjectUuid, laboratoryUuid, academicPeriodId, teacherId, subjectId, laboratoryId);

        if (baseScheduleRepository.existsLaboratoryConflictExcludingId(academicPeriodId, laboratoryId, weekDay, timeRange, baseScheduleId)) {
            throw new LaboratoryScheduleConflictException();
        }

        if (baseScheduleRepository.existsTeacherConflictExcludingId(academicPeriodId, teacherId, weekDay, timeRange, baseScheduleId)) {
            throw new TeacherScheduleConflictException();
        }
    }

    private void validateReferences(
            UUID academicPeriodUuid,
            UUID subjectUuid,
            UUID laboratoryUuid,
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId) {
        academicPeriodRepository.findById(academicPeriodId)
            .orElseThrow(() -> new AcademicPeriodNotFoundException(academicPeriodUuid));

        subjectRepository.findById(subjectId)
            .orElseThrow(() -> new SubjectNotFoundException(subjectUuid));

        if (!assignmentRepository.existsActiveByTeacherIdAndSubjectId(teacherId, subjectId)) {
            throw new TeacherSubjectAssignmentRequiredException();
        }

        if (!laboratoryChecker.existsActiveLaboratory(laboratoryId)) {
            throw new LaboratoryNotActiveException(laboratoryUuid);
        }
    }
}
