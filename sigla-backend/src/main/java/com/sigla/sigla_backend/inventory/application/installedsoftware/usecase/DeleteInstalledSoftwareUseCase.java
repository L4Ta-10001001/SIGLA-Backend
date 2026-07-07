package com.sigla.sigla_backend.inventory.application.installedsoftware.usecase;

import com.sigla.sigla_backend.inventory.domain.exception.InstalledSoftwareNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.InstalledSoftwareRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.InstalledSoftwareId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeleteInstalledSoftwareUseCase {

    private final InstalledSoftwareRepository repository;

    public DeleteInstalledSoftwareUseCase(InstalledSoftwareRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(UUID id) {
        var installedSoftwareId = InstalledSoftwareId.of(id);
        if (repository.findById(installedSoftwareId).isEmpty()) {
            throw new InstalledSoftwareNotFoundException(id.toString());
        }

        repository.deleteById(installedSoftwareId);
    }
}
