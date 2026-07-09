package com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.baseschedule;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.domain.model.BaseSchedule;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.StudentCount;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class BaseSchedulePersistenceMapper {

    private BaseSchedulePersistenceMapper() {
    }

    public static BaseScheduleJpaEntity toJpaEntity(BaseSchedule baseSchedule) {
        return new BaseScheduleJpaEntity(
            baseSchedule.id().value(),
            baseSchedule.academicPeriodId().value(),
            baseSchedule.teacherId().value(),
            baseSchedule.subjectId().value(),
            baseSchedule.laboratoryId().value(),
            baseSchedule.weekDay(),
            baseSchedule.timeRange().startTime(),
            baseSchedule.timeRange().endTime(),
            baseSchedule.registeredStudentCount().value(),
            baseSchedule.createdAt().value(),
            baseSchedule.updatedAt().value()
        );
    }

    public static BaseSchedule toDomain(BaseScheduleJpaEntity entity) {
        return BaseSchedule.restore(
            BaseScheduleId.from(entity.getId()),
            AcademicPeriodId.from(entity.getAcademicPeriodId()),
            TeacherId.from(entity.getTeacherId()),
            SubjectId.from(entity.getSubjectId()),
            LaboratoryId.from(entity.getLaboratoryId()),
            entity.getWeekDay(),
            TimeRange.of(entity.getStartTime(), entity.getEndTime()),
            StudentCount.from(entity.getRegisteredStudentCount()),
            DomainTimestamp.from(entity.getCreatedAt()),
            DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
