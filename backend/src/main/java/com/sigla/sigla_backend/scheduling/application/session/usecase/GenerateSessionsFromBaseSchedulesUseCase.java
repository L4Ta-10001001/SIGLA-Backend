package com.sigla.sigla_backend.scheduling.application.session.usecase;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.scheduling.application.session.command.GenerateSessionsFromSelectedBaseSchedulesCommand;
import com.sigla.sigla_backend.scheduling.application.session.dto.SessionResponse;
import com.sigla.sigla_backend.scheduling.domain.exception.AcademicPeriodNotValidException;
import com.sigla.sigla_backend.scheduling.domain.exception.BaseScheduleDoesNotBelongToAcademicPeriodException;
import com.sigla.sigla_backend.scheduling.domain.exception.BaseScheduleNotFoundException;
import com.sigla.sigla_backend.scheduling.domain.model.BaseSchedule;
import com.sigla.sigla_backend.scheduling.domain.model.Session;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;
import com.sigla.sigla_backend.scheduling.domain.service.AcademicPeriodChecker;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionDate;

@Service
public class GenerateSessionsFromBaseSchedulesUseCase {

    private final BaseScheduleRepository baseScheduleRepository;
    private final SessionRepository sessionRepository;
    private final AcademicPeriodChecker academicPeriodChecker;
    private final SessionValidator sessionValidator;

    public GenerateSessionsFromBaseSchedulesUseCase(
            BaseScheduleRepository baseScheduleRepository,
            SessionRepository sessionRepository,
            AcademicPeriodChecker academicPeriodChecker,
            SessionValidator sessionValidator) {
        this.baseScheduleRepository = baseScheduleRepository;
        this.sessionRepository = sessionRepository;
        this.academicPeriodChecker = academicPeriodChecker;
        this.sessionValidator = sessionValidator;
    }

    @Transactional
    public List<SessionResponse> execute(UUID academicPeriodUuid) {
        var academicPeriodId = AcademicPeriodId.from(academicPeriodUuid);
        var dateRange = academicPeriodChecker.findDateRange(academicPeriodId)
                .orElseThrow(() -> new AcademicPeriodNotValidException(academicPeriodUuid));
        var baseSchedules = baseScheduleRepository.findAllByAcademicPeriodId(academicPeriodId);
        var generatedSessions = new ArrayList<Session>();

        for (var baseSchedule : baseSchedules) {
            generatedSessions.addAll(generateSessionsForBaseSchedule(baseSchedule, dateRange.startDate(), dateRange.endDate()));
        }

        return generatedSessions.stream()
                .map(SessionResponse::from)
                .toList();
    }

    @Transactional
    public List<SessionResponse> execute(GenerateSessionsFromSelectedBaseSchedulesCommand command) {
        var academicPeriodId = AcademicPeriodId.from(command.academicPeriodId());
        var dateRange = academicPeriodChecker.findDateRange(academicPeriodId)
                .orElseThrow(() -> new AcademicPeriodNotValidException(command.academicPeriodId()));
        var baseSchedules = command.baseScheduleIds().stream()
                .distinct()
                .map(baseScheduleUuid -> findBaseScheduleForAcademicPeriod(baseScheduleUuid, academicPeriodId, command.academicPeriodId()))
                .toList();
        var generatedSessions = new ArrayList<Session>();

        for (var baseSchedule : baseSchedules) {
            generatedSessions.addAll(generateSessionsForBaseSchedule(baseSchedule, dateRange.startDate(), dateRange.endDate()));
        }

        return generatedSessions.stream()
                .map(SessionResponse::from)
                .toList();
    }

    private List<Session> generateSessionsForBaseSchedule(BaseSchedule baseSchedule, LocalDate startDate, LocalDate endDate) {
        var sessions = new ArrayList<Session>();
        var currentDate = firstMatchingDate(startDate, baseSchedule);

        while (!currentDate.isAfter(endDate)) {
            var sessionDate = SessionDate.from(currentDate);

            if (!sessionRepository.existsByBaseScheduleIdAndDate(baseSchedule.id(), sessionDate)) {
                sessionValidator.validateForAutomaticGeneration(
                        baseSchedule.academicPeriodId().value(),
                        baseSchedule.subjectId().value(),
                        baseSchedule.laboratoryId().value(),
                        baseSchedule.academicPeriodId(),
                        baseSchedule.teacherId(),
                        baseSchedule.subjectId(),
                        baseSchedule.laboratoryId(),
                        sessionDate,
                        baseSchedule.timeRange()
                );

                sessions.add(sessionRepository.save(Session.createFromBaseSchedule(baseSchedule, sessionDate)));
            }

            currentDate = currentDate.plusWeeks(1);
        }

        return sessions;
    }

    private BaseSchedule findBaseScheduleForAcademicPeriod(
            UUID baseScheduleUuid,
            AcademicPeriodId academicPeriodId,
            UUID academicPeriodUuid) {
        var baseScheduleId = BaseScheduleId.from(baseScheduleUuid);
        var baseSchedule = baseScheduleRepository.findById(baseScheduleId)
                .orElseThrow(() -> new BaseScheduleNotFoundException(baseScheduleUuid));

        if (!baseSchedule.academicPeriodId().equals(academicPeriodId)) {
            throw new BaseScheduleDoesNotBelongToAcademicPeriodException(baseScheduleUuid, academicPeriodUuid);
        }

        return baseSchedule;
    }

    private LocalDate firstMatchingDate(LocalDate startDate, BaseSchedule baseSchedule) {
        var targetDay = baseSchedule.weekDay().toDayOfWeek();
        var currentDate = startDate;

        while (currentDate.getDayOfWeek() != targetDay) {
            currentDate = currentDate.plusDays(1);
        }

        return currentDate;
    }
}
