package com.sigla.sigla_backend.scheduling.application.baseschedule.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.application.baseschedule.dto.BaseScheduleResponse;
import com.sigla.sigla_backend.scheduling.domain.repository.BaseScheduleRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;

@Service
public class ListBaseSchedulesByLaboratoryUseCase {

    private final BaseScheduleRepository baseScheduleRepository;

    public ListBaseSchedulesByLaboratoryUseCase(BaseScheduleRepository baseScheduleRepository) {
        this.baseScheduleRepository = baseScheduleRepository;
    }

    @Transactional(readOnly = true)
    public List<BaseScheduleResponse> execute(UUID laboratoryUuid) {
        return baseScheduleRepository.findAllByLaboratoryId(LaboratoryId.from(laboratoryUuid))
            .stream()
            .map(BaseScheduleResponse::from)
            .toList();
    }
}
