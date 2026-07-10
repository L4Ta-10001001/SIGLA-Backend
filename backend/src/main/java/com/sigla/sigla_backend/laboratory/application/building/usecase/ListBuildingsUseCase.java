package com.sigla.sigla_backend.laboratory.application.building.usecase;

import com.sigla.sigla_backend.laboratory.application.building.dto.BuildingResponse;
import com.sigla.sigla_backend.laboratory.domain.repository.BuildingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListBuildingsUseCase {

    private final BuildingRepository repository;

    public ListBuildingsUseCase(BuildingRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<BuildingResponse> execute() {
        return repository.findAll().stream()
                .map(BuildingResponse::from)
                .toList();
    }
}
