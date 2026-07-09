package com.sigla.sigla_backend.scheduling.application.baseschedule.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.domain.exception.BaseScheduleNotFoundException;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;

@Service
public class DeleteBaseScheduleUseCase {

    private final BaseScheduleRepository baseScheduleRepository;

    public DeleteBaseScheduleUseCase(BaseScheduleRepository baseScheduleRepository) {
        this.baseScheduleRepository = baseScheduleRepository;
    }

    @Transactional
    public void execute(UUID id) {
        var baseScheduleId = BaseScheduleId.from(id);

        baseScheduleRepository.findById(baseScheduleId)
            .orElseThrow(() -> new BaseScheduleNotFoundException(id));

        baseScheduleRepository.deleteById(baseScheduleId);
    }
}
