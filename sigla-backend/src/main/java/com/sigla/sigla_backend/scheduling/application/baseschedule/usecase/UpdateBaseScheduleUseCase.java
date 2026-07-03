package com.sigla.sigla_backend.scheduling.application.baseschedule.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.application.baseschedule.command.UpdateBaseScheduleCommand;
import com.sigla.sigla_backend.scheduling.application.baseschedule.dto.BaseScheduleResponse;
import com.sigla.sigla_backend.scheduling.domain.exception.BaseScheduleNotFoundException;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.StudentCount;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;
import com.sigla.sigla_backend.scheduling.domain.valueobject.WeekDay;

@Service
public class UpdateBaseScheduleUseCase {

    private final BaseScheduleRepository baseScheduleRepository;
    private final BaseScheduleValidator baseScheduleValidator;

    public UpdateBaseScheduleUseCase(
            BaseScheduleRepository baseScheduleRepository,
            BaseScheduleValidator baseScheduleValidator) {
        this.baseScheduleRepository = baseScheduleRepository;
        this.baseScheduleValidator = baseScheduleValidator;
    }

    @Transactional
    public BaseScheduleResponse execute(UpdateBaseScheduleCommand command) {
        var baseScheduleId = BaseScheduleId.from(command.id());
        var academicPeriodId = AcademicPeriodId.from(command.academicPeriodId());
        var teacherId = TeacherId.from(command.teacherId());
        var subjectId = SubjectId.from(command.subjectId());
        var laboratoryId = LaboratoryId.from(command.laboratoryId());
        var weekDay = WeekDay.from(command.weekDay());
        var timeRange = TimeRange.of(command.startTime(), command.endTime());
        var registeredStudentCount = StudentCount.from(command.registeredStudentCount());
        var baseSchedule = baseScheduleRepository.findById(baseScheduleId)
            .orElseThrow(() -> new BaseScheduleNotFoundException(command.id()));

        baseScheduleValidator.validateForUpdate(
            command.academicPeriodId(),
            command.subjectId(),
            command.laboratoryId(),
            baseScheduleId,
            academicPeriodId,
            teacherId,
            subjectId,
            laboratoryId,
            weekDay,
            timeRange
        );

        baseSchedule.update(
            academicPeriodId,
            teacherId,
            subjectId,
            laboratoryId,
            weekDay,
            timeRange,
            registeredStudentCount
        );
        return BaseScheduleResponse.from(baseScheduleRepository.save(baseSchedule));
    }
}
