package com.sigla.sigla_backend.laboratory.application.building.usecase;

import com.sigla.sigla_backend.laboratory.application.building.command.CreateBuildingCommand;
import com.sigla.sigla_backend.laboratory.application.building.dto.BuildingResponse;
import com.sigla.sigla_backend.laboratory.domain.exception.BuildingAlreadyExistsException;
import com.sigla.sigla_backend.laboratory.domain.model.Building;
import com.sigla.sigla_backend.laboratory.domain.repository.BuildingRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingName;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateBuildingUseCase {

    private final BuildingRepository repository;

    public CreateBuildingUseCase(BuildingRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public BuildingResponse execute(CreateBuildingCommand command) {
        if (repository.existsByName(new BuildingName(command.name()))) {
            throw new BuildingAlreadyExistsException(command.name());
        }

        return BuildingResponse.from(repository.save(
                Building.create(command.name(), command.description(), command.totalFloors())));
    }
}
