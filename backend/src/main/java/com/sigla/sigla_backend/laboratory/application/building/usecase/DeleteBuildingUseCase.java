package com.sigla.sigla_backend.laboratory.application.building.usecase;

import com.sigla.sigla_backend.laboratory.domain.exception.BuildingHasLaboratoriesException;
import com.sigla.sigla_backend.laboratory.domain.exception.BuildingNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.repository.BuildingRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeleteBuildingUseCase {

    private final BuildingRepository repository;

    public DeleteBuildingUseCase(BuildingRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(UUID id) {
        var buildingId = BuildingId.of(id);
        if (repository.findById(buildingId).isEmpty()) {
            throw new BuildingNotFoundException(id.toString());
        }
        if (repository.hasLaboratories(buildingId)) {
            throw new BuildingHasLaboratoriesException(id.toString());
        }

        repository.deleteById(buildingId);
    }
}
