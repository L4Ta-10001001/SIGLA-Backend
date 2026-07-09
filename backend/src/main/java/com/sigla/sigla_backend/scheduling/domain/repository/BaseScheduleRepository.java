package com.sigla.sigla_backend.scheduling.domain.repository;

import java.util.List;
import java.util.Optional;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.domain.model.BaseSchedule;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;
import com.sigla.sigla_backend.scheduling.domain.valueobject.WeekDay;

public interface BaseScheduleRepository {

    BaseSchedule save(BaseSchedule baseSchedule);

    Optional<BaseSchedule> findById(BaseScheduleId id);

    List<BaseSchedule> findAll();

    List<BaseSchedule> findAllByAcademicPeriodId(AcademicPeriodId academicPeriodId);

    List<BaseSchedule> findAllByTeacherId(TeacherId teacherId);

    List<BaseSchedule> findAllByLaboratoryId(LaboratoryId laboratoryId);

    boolean existsLaboratoryConflict(
            AcademicPeriodId academicPeriodId,
            LaboratoryId laboratoryId,
            WeekDay weekDay,
            TimeRange timeRange);

    boolean existsLaboratoryConflictExcludingId(
            AcademicPeriodId academicPeriodId,
            LaboratoryId laboratoryId,
            WeekDay weekDay,
            TimeRange timeRange,
            BaseScheduleId excludedId);

    boolean existsTeacherConflict(
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            WeekDay weekDay,
            TimeRange timeRange);

    boolean existsTeacherConflictExcludingId(
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            WeekDay weekDay,
            TimeRange timeRange,
            BaseScheduleId excludedId);

    void deleteById(BaseScheduleId id);
}
