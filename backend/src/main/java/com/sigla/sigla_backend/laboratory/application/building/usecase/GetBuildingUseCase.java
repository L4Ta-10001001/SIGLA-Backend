package com.sigla.sigla_backend.laboratory.application.building.usecase;

import com.sigla.sigla_backend.laboratory.application.building.dto.BuildingResponse;
import com.sigla.sigla_backend.laboratory.domain.exception.BuildingNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.repository.BuildingRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class GetBuildingUseCase {

    private final BuildingRepository repository;

    public GetBuildingUseCase(BuildingRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public BuildingResponse execute(UUID id) {
        return repository.findById(BuildingId.of(id))
                .map(BuildingResponse::from)
                .orElseThrow(() -> new BuildingNotFoundException(id.toString()));
    }
}
