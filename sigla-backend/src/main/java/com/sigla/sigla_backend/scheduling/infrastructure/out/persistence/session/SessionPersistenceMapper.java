package com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.session;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.domain.model.Session;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionDate;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.StudentCount;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class SessionPersistenceMapper {

    private SessionPersistenceMapper() {
    }

    public static SessionJpaEntity toJpaEntity(Session session) {
        return new SessionJpaEntity(
                session.id().value(),
                session.baseScheduleId() == null ? null : session.baseScheduleId().value(),
                session.academicPeriodId().value(),
                session.teacherId().value(),
                session.subjectId().value(),
                session.laboratoryId().value(),
                session.sessionDate().value(),
                session.timeRange().startTime(),
                session.timeRange().endTime(),
                session.registeredStudentCount().value(),
                session.attendedStudentCount().value(),
                session.status(),
                session.teacherAttendance(),
                session.createdAt().value(),
                session.updatedAt().value()
        );
    }

    public static Session toDomain(SessionJpaEntity entity) {
        return Session.restore(
                SessionId.from(entity.getId()),
                entity.getBaseScheduleId() == null ? null : BaseScheduleId.from(entity.getBaseScheduleId()),
                AcademicPeriodId.from(entity.getAcademicPeriodId()),
                TeacherId.from(entity.getTeacherId()),
                SubjectId.from(entity.getSubjectId()),
                LaboratoryId.from(entity.getLaboratoryId()),
                SessionDate.from(entity.getDate()),
                TimeRange.of(entity.getStartTime(), entity.getEndTime()),
                StudentCount.from(entity.getRegisteredStudentCount()),
                StudentCount.from(entity.getAttendedStudentCount()),
                entity.getStatus(),
                entity.getTeacherAttendance(),
                DomainTimestamp.from(entity.getCreatedAt()),
                DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
