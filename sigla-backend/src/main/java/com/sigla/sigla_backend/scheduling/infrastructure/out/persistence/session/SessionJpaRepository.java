package com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.session;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SessionJpaRepository extends JpaRepository<SessionJpaEntity, UUID> {

    List<SessionJpaEntity> findAllByDate(LocalDate date);

    List<SessionJpaEntity> findAllByLaboratoryId(UUID laboratoryId);

    boolean existsByBaseScheduleIdAndDate(UUID baseScheduleId, LocalDate date);

    @Query("""
        SELECT COUNT(session) > 0
        FROM SessionJpaEntity session
        WHERE session.laboratoryId = :laboratoryId
          AND session.date = :date
          AND session.status <> com.sigla.sigla_backend.scheduling.domain.model.SessionStatus.CANCELLED
          AND session.startTime < :endTime
          AND session.endTime > :startTime
        """)
    boolean existsLaboratoryConflict(
            @Param("laboratoryId") UUID laboratoryId,
            @Param("date") LocalDate date,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime);

    @Query("""
        SELECT COUNT(session) > 0
        FROM SessionJpaEntity session
        WHERE session.laboratoryId = :laboratoryId
          AND session.date = :date
          AND session.status <> com.sigla.sigla_backend.scheduling.domain.model.SessionStatus.CANCELLED
          AND session.startTime < :endTime
          AND session.endTime > :startTime
          AND session.id <> :excludedId
        """)
    boolean existsLaboratoryConflictExcludingId(
            @Param("laboratoryId") UUID laboratoryId,
            @Param("date") LocalDate date,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime,
            @Param("excludedId") UUID excludedId);

    @Query("""
        SELECT COUNT(session) > 0
        FROM SessionJpaEntity session
        WHERE session.teacherId = :teacherId
          AND session.date = :date
          AND session.status <> com.sigla.sigla_backend.scheduling.domain.model.SessionStatus.CANCELLED
          AND session.startTime < :endTime
          AND session.endTime > :startTime
        """)
    boolean existsTeacherConflict(
            @Param("teacherId") UUID teacherId,
            @Param("date") LocalDate date,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime);

    @Query("""
        SELECT COUNT(session) > 0
        FROM SessionJpaEntity session
        WHERE session.teacherId = :teacherId
          AND session.date = :date
          AND session.status <> com.sigla.sigla_backend.scheduling.domain.model.SessionStatus.CANCELLED
          AND session.startTime < :endTime
          AND session.endTime > :startTime
          AND session.id <> :excludedId
        """)
    boolean existsTeacherConflictExcludingId(
            @Param("teacherId") UUID teacherId,
            @Param("date") LocalDate date,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime,
            @Param("excludedId") UUID excludedId);
}
