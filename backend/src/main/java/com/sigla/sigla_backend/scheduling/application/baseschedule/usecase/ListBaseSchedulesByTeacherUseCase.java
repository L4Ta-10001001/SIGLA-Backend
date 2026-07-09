package com.sigla.sigla_backend.scheduling.application.baseschedule.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.application.baseschedule.dto.BaseScheduleResponse;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;

@Service
public class ListBaseSchedulesByTeacherUseCase {

    private final BaseScheduleRepository baseScheduleRepository;

    public ListBaseSchedulesByTeacherUseCase(BaseScheduleRepository baseScheduleRepository) {
        this.baseScheduleRepository = baseScheduleRepository;
    }

    @Transactional(readOnly = true)
    public List<BaseScheduleResponse> execute(UUID teacherUuid) {
        return baseScheduleRepository.findAllByTeacherId(TeacherId.from(teacherUuid))
            .stream()
            .map(BaseScheduleResponse::from)
            .toList();
    }
}
