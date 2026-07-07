package com.sigla.sigla_backend.inventory.application.installedsoftware.usecase;

import com.sigla.sigla_backend.inventory.application.installedsoftware.command.UpdateInstalledSoftwareCommand;
import com.sigla.sigla_backend.inventory.application.installedsoftware.dto.InstalledSoftwareResponse;
import com.sigla.sigla_backend.inventory.domain.exception.InstalledSoftwareNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.InstalledSoftwareRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.InstalledSoftwareId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateInstalledSoftwareUseCase {

    private final InstalledSoftwareRepository repository;
    private final InstalledSoftwareValidator validator;

    public UpdateInstalledSoftwareUseCase(InstalledSoftwareRepository repository, InstalledSoftwareValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional
    public InstalledSoftwareResponse execute(UpdateInstalledSoftwareCommand command) {
        var installedSoftwareId = InstalledSoftwareId.of(command.id());
        var installedSoftware = repository.findById(installedSoftwareId)
                .orElseThrow(() -> new InstalledSoftwareNotFoundException(command.id().toString()));

        var equipmentId = validator.validateComputerEquipment(command.equipmentId());

        installedSoftware.update(equipmentId, command.name(), command.version());
        return InstalledSoftwareResponse.from(repository.save(installedSoftware));
    }
}
