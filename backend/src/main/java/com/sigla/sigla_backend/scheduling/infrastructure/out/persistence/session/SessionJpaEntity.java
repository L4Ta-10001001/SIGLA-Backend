package com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.session;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import com.sigla.sigla_backend.scheduling.domain.model.SessionStatus;
import com.sigla.sigla_backend.scheduling.domain.model.TeacherAttendance;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sessions")
public class SessionJpaEntity {

    @Id
    private UUID id;

    @Column(name = "base_schedule_id")
    private UUID baseScheduleId;

    @Column(name = "academic_period_id", nullable = false)
    private UUID academicPeriodId;

    @Column(name = "teacher_id", nullable = false)
    private UUID teacherId;

    @Column(name = "subject_id", nullable = false)
    private UUID subjectId;

    @Column(name = "laboratory_id", nullable = false)
    private UUID laboratoryId;

    @Column(nullable = false)
    private LocalDate date;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Column(name = "registered_student_count", nullable = false)
    private int registeredStudentCount;

    @Column(name = "attended_student_count", nullable = false)
    private int attendedStudentCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SessionStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "teacher_attendance", nullable = false, length = 20)
    private TeacherAttendance teacherAttendance;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected SessionJpaEntity() {
    }

    public SessionJpaEntity(
            UUID id,
            UUID baseScheduleId,
            UUID academicPeriodId,
            UUID teacherId,
            UUID subjectId,
            UUID laboratoryId,
            LocalDate date,
            LocalTime startTime,
            LocalTime endTime,
            int registeredStudentCount,
            int attendedStudentCount,
            SessionStatus status,
            TeacherAttendance teacherAttendance,
            Instant createdAt,
            Instant updatedAt) {
        this.id = id;
        this.baseScheduleId = baseScheduleId;
        this.academicPeriodId = academicPeriodId;
        this.teacherId = teacherId;
        this.subjectId = subjectId;
        this.laboratoryId = laboratoryId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.registeredStudentCount = registeredStudentCount;
        this.attendedStudentCount = attendedStudentCount;
        this.status = status;
        this.teacherAttendance = teacherAttendance;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() { return id; }
    public UUID getBaseScheduleId() { return baseScheduleId; }
    public UUID getAcademicPeriodId() { return academicPeriodId; }
    public UUID getTeacherId() { return teacherId; }
    public UUID getSubjectId() { return subjectId; }
    public UUID getLaboratoryId() { return laboratoryId; }
    public LocalDate getDate() { return date; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public int getRegisteredStudentCount() { return registeredStudentCount; }
    public int getAttendedStudentCount() { return attendedStudentCount; }
    public SessionStatus getStatus() { return status; }
    public TeacherAttendance getTeacherAttendance() { return teacherAttendance; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
