package com.sigla.sigla_backend.laboratory.application.building.usecase;

import com.sigla.sigla_backend.laboratory.application.building.command.UpdateBuildingCommand;
import com.sigla.sigla_backend.laboratory.application.building.dto.BuildingResponse;
import com.sigla.sigla_backend.laboratory.domain.exception.BuildingAlreadyExistsException;
import com.sigla.sigla_backend.laboratory.domain.exception.BuildingNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.repository.BuildingRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingName;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateBuildingUseCase {

    private final BuildingRepository repository;

    public UpdateBuildingUseCase(BuildingRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public BuildingResponse execute(UpdateBuildingCommand command) {
        var buildingId = BuildingId.of(command.id());
        var building = repository.findById(buildingId)
                .orElseThrow(() -> new BuildingNotFoundException(command.id().toString()));

        if (repository.existsByNameExcludingId(new BuildingName(command.name()), buildingId)) {
            throw new BuildingAlreadyExistsException(command.name());
        }

        building.update(command.name(), command.description(), command.totalFloors());
        return BuildingResponse.from(repository.save(building));
    }
}
