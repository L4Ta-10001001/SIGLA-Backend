package com.sigla.sigla_backend.scheduling.domain.repository;

import java.util.List;
import java.util.Optional;

import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.domain.model.Session;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionDate;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;

public interface SessionRepository {

    Session save(Session session);

    Optional<Session> findById(SessionId id);

    List<Session> findAll();

    List<Session> findAllByDate(SessionDate sessionDate);

    List<Session> findAllByLaboratoryId(LaboratoryId laboratoryId);

    boolean existsByBaseScheduleIdAndDate(BaseScheduleId baseScheduleId, SessionDate sessionDate);

    boolean existsLaboratoryConflict(LaboratoryId laboratoryId, SessionDate sessionDate, TimeRange timeRange);

    boolean existsLaboratoryConflictExcludingId(
            LaboratoryId laboratoryId,
            SessionDate sessionDate,
            TimeRange timeRange,
            SessionId excludedId);

    boolean existsTeacherConflict(TeacherId teacherId, SessionDate sessionDate, TimeRange timeRange);

    boolean existsTeacherConflictExcludingId(
            TeacherId teacherId,
            SessionDate sessionDate,
            TimeRange timeRange,
            SessionId excludedId);

    void deleteById(SessionId id);
}
