package com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.session;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.domain.model.Session;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionDate;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;

@Repository
public class SessionPersistenceAdapter implements SessionRepository {

    private final SessionJpaRepository sessionJpaRepository;

    public SessionPersistenceAdapter(SessionJpaRepository sessionJpaRepository) {
        this.sessionJpaRepository = sessionJpaRepository;
    }

    @Override
    public Session save(Session session) {
        var entity = sessionJpaRepository.save(SessionPersistenceMapper.toJpaEntity(session));
        return SessionPersistenceMapper.toDomain(entity);
    }

    @Override
    public Optional<Session> findById(SessionId id) {
        return sessionJpaRepository.findById(id.value())
                .map(SessionPersistenceMapper::toDomain);
    }

    @Override
    public List<Session> findAll() {
        return sessionJpaRepository.findAll().stream()
                .map(SessionPersistenceMapper::toDomain)
                .sorted(sessionComparator())
                .toList();
    }

    @Override
    public List<Session> findAllByDate(SessionDate sessionDate) {
        return sessionJpaRepository.findAllByDate(sessionDate.value()).stream()
                .map(SessionPersistenceMapper::toDomain)
                .sorted(sessionComparator())
                .toList();
    }

    @Override
    public List<Session> findAllByLaboratoryId(LaboratoryId laboratoryId) {
        return sessionJpaRepository.findAllByLaboratoryId(laboratoryId.value()).stream()
                .map(SessionPersistenceMapper::toDomain)
                .sorted(sessionComparator())
                .toList();
    }

    @Override
    public boolean existsByBaseScheduleIdAndDate(BaseScheduleId baseScheduleId, SessionDate sessionDate) {
        return sessionJpaRepository.existsByBaseScheduleIdAndDate(baseScheduleId.value(), sessionDate.value());
    }

    @Override
    public boolean existsLaboratoryConflict(LaboratoryId laboratoryId, SessionDate sessionDate, TimeRange timeRange) {
        return sessionJpaRepository.existsLaboratoryConflict(
                laboratoryId.value(),
                sessionDate.value(),
                timeRange.startTime(),
                timeRange.endTime()
        );
    }

    @Override
    public boolean existsLaboratoryConflictExcludingId(
            LaboratoryId laboratoryId,
            SessionDate sessionDate,
            TimeRange timeRange,
            SessionId excludedId) {
        return sessionJpaRepository.existsLaboratoryConflictExcludingId(
                laboratoryId.value(),
                sessionDate.value(),
                timeRange.startTime(),
                timeRange.endTime(),
                excludedId.value()
        );
    }

    @Override
    public boolean existsTeacherConflict(TeacherId teacherId, SessionDate sessionDate, TimeRange timeRange) {
        return sessionJpaRepository.existsTeacherConflict(
                teacherId.value(),
                sessionDate.value(),
                timeRange.startTime(),
                timeRange.endTime()
        );
    }

    @Override
    public boolean existsTeacherConflictExcludingId(
            TeacherId teacherId,
            SessionDate sessionDate,
            TimeRange timeRange,
            SessionId excludedId) {
        return sessionJpaRepository.existsTeacherConflictExcludingId(
                teacherId.value(),
                sessionDate.value(),
                timeRange.startTime(),
                timeRange.endTime(),
                excludedId.value()
        );
    }

    @Override
    public void deleteById(SessionId id) {
        sessionJpaRepository.deleteById(id.value());
    }

    private Comparator<Session> sessionComparator() {
        return Comparator.comparing((Session session) -> session.sessionDate().value())
                .thenComparing(session -> session.timeRange().startTime());
    }
}
