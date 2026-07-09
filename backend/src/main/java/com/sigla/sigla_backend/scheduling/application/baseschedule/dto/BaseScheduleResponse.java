package com.sigla.sigla_backend.scheduling.application.baseschedule.dto;

import java.time.Instant;
import java.time.LocalTime;
import java.util.UUID;

import com.sigla.sigla_backend.scheduling.domain.model.BaseSchedule;

public record BaseScheduleResponse(
        UUID id,
        UUID academicPeriodId,
        UUID teacherId,
        UUID subjectId,
        UUID laboratoryId,
        String weekDay,
        LocalTime startTime,
        LocalTime endTime,
        int registeredStudentCount,
        Instant createdAt,
        Instant updatedAt) {

    public static BaseScheduleResponse from(BaseSchedule baseSchedule) {
        return new BaseScheduleResponse(
            baseSchedule.id().value(),
            baseSchedule.academicPeriodId().value(),
            baseSchedule.teacherId().value(),
            baseSchedule.subjectId().value(),
            baseSchedule.laboratoryId().value(),
            baseSchedule.weekDay().name(),
            baseSchedule.timeRange().startTime(),
            baseSchedule.timeRange().endTime(),
            baseSchedule.registeredStudentCount().value(),
            baseSchedule.createdAt().value(),
            baseSchedule.updatedAt().value()
        );
    }
}
