package com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.baseschedule;

import java.time.Instant;
import java.time.LocalTime;
import java.util.UUID;

import com.sigla.sigla_backend.scheduling.domain.valueobject.WeekDay;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "base_schedules")
public class BaseScheduleJpaEntity {

    @Id
    private UUID id;

    @Column(name = "academic_period_id", nullable = false)
    private UUID academicPeriodId;

    @Column(name = "teacher_id", nullable = false)
    private UUID teacherId;

    @Column(name = "subject_id", nullable = false)
    private UUID subjectId;

    @Column(name = "laboratory_id", nullable = false)
    private UUID laboratoryId;

    @Enumerated(EnumType.STRING)
    @Column(name = "week_day", nullable = false, length = 20)
    private WeekDay weekDay;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Column(name = "registered_student_count", nullable = false)
    private int registeredStudentCount;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected BaseScheduleJpaEntity() {
    }

    public BaseScheduleJpaEntity(
            UUID id,
            UUID academicPeriodId,
            UUID teacherId,
            UUID subjectId,
            UUID laboratoryId,
            WeekDay weekDay,
            LocalTime startTime,
            LocalTime endTime,
            int registeredStudentCount,
            Instant createdAt,
            Instant updatedAt) {
        this.id = id;
        this.academicPeriodId = academicPeriodId;
        this.teacherId = teacherId;
        this.subjectId = subjectId;
        this.laboratoryId = laboratoryId;
        this.weekDay = weekDay;
        this.startTime = startTime;
        this.endTime = endTime;
        this.registeredStudentCount = registeredStudentCount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public UUID getAcademicPeriodId() {
        return academicPeriodId;
    }

    public UUID getTeacherId() {
        return teacherId;
    }

    public UUID getSubjectId() {
        return subjectId;
    }

    public UUID getLaboratoryId() {
        return laboratoryId;
    }

    public WeekDay getWeekDay() {
        return weekDay;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public int getRegisteredStudentCount() {
        return registeredStudentCount;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
