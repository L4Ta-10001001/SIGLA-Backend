package com.sigla.sigla_backend.scheduling.application.baseschedule.usecase;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.application.baseschedule.dto.BaseScheduleResponse;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;

@Service
public class ListBaseSchedulesUseCase {

    private final BaseScheduleRepository baseScheduleRepository;

    public ListBaseSchedulesUseCase(BaseScheduleRepository baseScheduleRepository) {
        this.baseScheduleRepository = baseScheduleRepository;
    }

    @Transactional(readOnly = true)
    public List<BaseScheduleResponse> execute() {
        return baseScheduleRepository.findAll()
            .stream()
            .map(BaseScheduleResponse::from)
            .toList();
    }
}
