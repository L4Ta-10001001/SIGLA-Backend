package com.sigla.sigla_backend.scheduling.application.baseschedule.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.application.baseschedule.dto.BaseScheduleResponse;
import com.sigla.sigla_backend.scheduling.domain.exception.BaseScheduleNotFoundException;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;

@Service
public class GetBaseScheduleUseCase {

    private final BaseScheduleRepository baseScheduleRepository;

    public GetBaseScheduleUseCase(BaseScheduleRepository baseScheduleRepository) {
        this.baseScheduleRepository = baseScheduleRepository;
    }

    @Transactional(readOnly = true)
    public BaseScheduleResponse execute(UUID id) {
        return baseScheduleRepository.findById(BaseScheduleId.from(id))
            .map(BaseScheduleResponse::from)
            .orElseThrow(() -> new BaseScheduleNotFoundException(id));
    }
}
