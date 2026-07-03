package com.sigla.sigla_backend.scheduling.application.session.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.application.session.command.CreateManualSessionCommand;
import com.sigla.sigla_backend.scheduling.application.session.dto.SessionResponse;
import com.sigla.sigla_backend.scheduling.domain.model.Session;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionDate;
import com.sigla.sigla_backend.scheduling.domain.valueobject.StudentCount;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;

@Service
public class CreateManualSessionUseCase {

    private final SessionRepository sessionRepository;
    private final SessionValidator sessionValidator;

    public CreateManualSessionUseCase(SessionRepository sessionRepository, SessionValidator sessionValidator) {
        this.sessionRepository = sessionRepository;
        this.sessionValidator = sessionValidator;
    }

    @Transactional
    public SessionResponse execute(CreateManualSessionCommand command) {
        var academicPeriodId = AcademicPeriodId.from(command.academicPeriodId());
        var teacherId = TeacherId.from(command.teacherId());
        var subjectId = SubjectId.from(command.subjectId());
        var laboratoryId = LaboratoryId.from(command.laboratoryId());
        var sessionDate = SessionDate.from(command.date());
        var timeRange = TimeRange.of(command.startTime(), command.endTime());
        var registeredStudentCount = StudentCount.from(command.registeredStudentCount());
        var attendedStudentCount = StudentCount.from(command.attendedStudentCount());

        sessionValidator.validateForCreate(
                command.academicPeriodId(),
                command.subjectId(),
                command.laboratoryId(),
                academicPeriodId,
                teacherId,
                subjectId,
                laboratoryId,
                sessionDate,
                timeRange
        );

        var session = Session.createManual(
                academicPeriodId,
                teacherId,
                subjectId,
                laboratoryId,
                sessionDate,
                timeRange,
                registeredStudentCount,
                attendedStudentCount
        );

        return SessionResponse.from(sessionRepository.save(session));
    }
}
