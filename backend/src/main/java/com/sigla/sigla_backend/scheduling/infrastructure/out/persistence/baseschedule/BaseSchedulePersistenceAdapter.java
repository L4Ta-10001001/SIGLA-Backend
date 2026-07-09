package com.sigla.sigla_backend.scheduling.infrastructure.out.persistence.baseschedule;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.domain.model.BaseSchedule;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;
import com.sigla.sigla_backend.scheduling.domain.valueobject.WeekDay;

@Repository
public class BaseSchedulePersistenceAdapter implements BaseScheduleRepository {

    private final BaseScheduleJpaRepository baseScheduleJpaRepository;

    public BaseSchedulePersistenceAdapter(BaseScheduleJpaRepository baseScheduleJpaRepository) {
        this.baseScheduleJpaRepository = baseScheduleJpaRepository;
    }

    @Override
    public BaseSchedule save(BaseSchedule baseSchedule) {
        var entity = baseScheduleJpaRepository.save(BaseSchedulePersistenceMapper.toJpaEntity(baseSchedule));
        return BaseSchedulePersistenceMapper.toDomain(entity);
    }

    @Override
    public Optional<BaseSchedule> findById(BaseScheduleId id) {
        return baseScheduleJpaRepository.findById(id.value())
            .map(BaseSchedulePersistenceMapper::toDomain);
    }

    @Override
    public List<BaseSchedule> findAll() {
        return baseScheduleJpaRepository.findAll()
            .stream()
            .map(BaseSchedulePersistenceMapper::toDomain)
            .sorted(scheduleComparator())
            .toList();
    }

    @Override
    public List<BaseSchedule> findAllByAcademicPeriodId(AcademicPeriodId academicPeriodId) {
        return baseScheduleJpaRepository.findAllByAcademicPeriodId(academicPeriodId.value())
            .stream()
            .map(BaseSchedulePersistenceMapper::toDomain)
            .sorted(scheduleComparator())
            .toList();
    }

    @Override
    public List<BaseSchedule> findAllByTeacherId(TeacherId teacherId) {
        return baseScheduleJpaRepository.findAllByTeacherId(teacherId.value())
            .stream()
            .map(BaseSchedulePersistenceMapper::toDomain)
            .sorted(scheduleComparator())
            .toList();
    }

    @Override
    public List<BaseSchedule> findAllByLaboratoryId(LaboratoryId laboratoryId) {
        return baseScheduleJpaRepository.findAllByLaboratoryId(laboratoryId.value())
            .stream()
            .map(BaseSchedulePersistenceMapper::toDomain)
            .sorted(scheduleComparator())
            .toList();
    }

    @Override
    public boolean existsLaboratoryConflict(
            AcademicPeriodId academicPeriodId,
            LaboratoryId laboratoryId,
            WeekDay weekDay,
            TimeRange timeRange) {
        return baseScheduleJpaRepository.existsLaboratoryConflict(
            academicPeriodId.value(),
            laboratoryId.value(),
            weekDay,
            timeRange.startTime(),
            timeRange.endTime()
        );
    }

    @Override
    public boolean existsLaboratoryConflictExcludingId(
            AcademicPeriodId academicPeriodId,
            LaboratoryId laboratoryId,
            WeekDay weekDay,
            TimeRange timeRange,
            BaseScheduleId excludedId) {
        return baseScheduleJpaRepository.existsLaboratoryConflictExcludingId(
            academicPeriodId.value(),
            laboratoryId.value(),
            weekDay,
            timeRange.startTime(),
            timeRange.endTime(),
            excludedId.value()
        );
    }

    @Override
    public boolean existsTeacherConflict(
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            WeekDay weekDay,
            TimeRange timeRange) {
        return baseScheduleJpaRepository.existsTeacherConflict(
            academicPeriodId.value(),
            teacherId.value(),
            weekDay,
            timeRange.startTime(),
            timeRange.endTime()
        );
    }

    @Override
    public boolean existsTeacherConflictExcludingId(
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            WeekDay weekDay,
            TimeRange timeRange,
            BaseScheduleId excludedId) {
        return baseScheduleJpaRepository.existsTeacherConflictExcludingId(
            academicPeriodId.value(),
            teacherId.value(),
            weekDay,
            timeRange.startTime(),
            timeRange.endTime(),
            excludedId.value()
        );
    }

    @Override
    public void deleteById(BaseScheduleId id) {
        baseScheduleJpaRepository.deleteById(id.value());
    }

    private Comparator<BaseSchedule> scheduleComparator() {
        return Comparator.comparing(BaseSchedule::weekDay)
            .thenComparing(baseSchedule -> baseSchedule.timeRange().startTime());
    }
}
