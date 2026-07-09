package com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.baseschedule;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sigla.sigla_backend.scheduling.domain.valueobject.WeekDay;

public interface BaseScheduleJpaRepository extends JpaRepository<BaseScheduleJpaEntity, UUID> {

    List<BaseScheduleJpaEntity> findAllByAcademicPeriodId(UUID academicPeriodId);

    List<BaseScheduleJpaEntity> findAllByTeacherId(UUID teacherId);

    List<BaseScheduleJpaEntity> findAllByLaboratoryId(UUID laboratoryId);

    @Query("""
        SELECT COUNT(baseSchedule) > 0
        FROM BaseScheduleJpaEntity baseSchedule
        WHERE baseSchedule.academicPeriodId = :academicPeriodId
          AND baseSchedule.laboratoryId = :laboratoryId
          AND baseSchedule.weekDay = :weekDay
          AND baseSchedule.startTime < :endTime
          AND baseSchedule.endTime > :startTime
        """)
    boolean existsLaboratoryConflict(
            @Param("academicPeriodId") UUID academicPeriodId,
            @Param("laboratoryId") UUID laboratoryId,
            @Param("weekDay") WeekDay weekDay,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime);

    @Query("""
        SELECT COUNT(baseSchedule) > 0
        FROM BaseScheduleJpaEntity baseSchedule
        WHERE baseSchedule.academicPeriodId = :academicPeriodId
          AND baseSchedule.laboratoryId = :laboratoryId
          AND baseSchedule.weekDay = :weekDay
          AND baseSchedule.startTime < :endTime
          AND baseSchedule.endTime > :startTime
          AND baseSchedule.id <> :excludedId
        """)
    boolean existsLaboratoryConflictExcludingId(
            @Param("academicPeriodId") UUID academicPeriodId,
            @Param("laboratoryId") UUID laboratoryId,
            @Param("weekDay") WeekDay weekDay,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime,
            @Param("excludedId") UUID excludedId);

    @Query("""
        SELECT COUNT(baseSchedule) > 0
        FROM BaseScheduleJpaEntity baseSchedule
        WHERE baseSchedule.academicPeriodId = :academicPeriodId
          AND baseSchedule.teacherId = :teacherId
          AND baseSchedule.weekDay = :weekDay
          AND baseSchedule.startTime < :endTime
          AND baseSchedule.endTime > :startTime
        """)
    boolean existsTeacherConflict(
            @Param("academicPeriodId") UUID academicPeriodId,
            @Param("teacherId") UUID teacherId,
            @Param("weekDay") WeekDay weekDay,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime);

    @Query("""
        SELECT COUNT(baseSchedule) > 0
        FROM BaseScheduleJpaEntity baseSchedule
        WHERE baseSchedule.academicPeriodId = :academicPeriodId
          AND baseSchedule.teacherId = :teacherId
          AND baseSchedule.weekDay = :weekDay
          AND baseSchedule.startTime < :endTime
          AND baseSchedule.endTime > :startTime
          AND baseSchedule.id <> :excludedId
        """)
    boolean existsTeacherConflictExcludingId(
            @Param("academicPeriodId") UUID academicPeriodId,
            @Param("teacherId") UUID teacherId,
            @Param("weekDay") WeekDay weekDay,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime,
            @Param("excludedId") UUID excludedId);
}
