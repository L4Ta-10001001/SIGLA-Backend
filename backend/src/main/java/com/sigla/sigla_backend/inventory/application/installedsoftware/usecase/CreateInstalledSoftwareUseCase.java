package com.sigla.sigla_backend.inventory.application.installedsoftware.usecase;

import com.sigla.sigla_backend.inventory.application.installedsoftware.command.CreateInstalledSoftwareCommand;
import com.sigla.sigla_backend.inventory.application.installedsoftware.dto.InstalledSoftwareResponse;
import com.sigla.sigla_backend.inventory.domain.model.InstalledSoftware;
import com.sigla.sigla_backend.inventory.domain.repository.InstalledSoftwareRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateInstalledSoftwareUseCase {

    private final InstalledSoftwareRepository repository;
    private final InstalledSoftwareValidator validator;

    public CreateInstalledSoftwareUseCase(InstalledSoftwareRepository repository, InstalledSoftwareValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional
    public InstalledSoftwareResponse execute(CreateInstalledSoftwareCommand command) {
        var equipmentId = validator.validateComputerEquipment(command.equipmentId());

        var installedSoftware = InstalledSoftware.create(equipmentId, command.name(), command.version());
        return InstalledSoftwareResponse.from(repository.save(installedSoftware));
    }
}
