package com.sigla.sigla_backend.inventory.application.installedsoftware.usecase;

import com.sigla.sigla_backend.inventory.application.installedsoftware.dto.InstalledSoftwareResponse;
import com.sigla.sigla_backend.inventory.domain.exception.InstalledSoftwareNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.InstalledSoftwareRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.InstalledSoftwareId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class GetInstalledSoftwareUseCase {

    private final InstalledSoftwareRepository repository;

    public GetInstalledSoftwareUseCase(InstalledSoftwareRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public InstalledSoftwareResponse execute(UUID id) {
        return repository.findById(InstalledSoftwareId.of(id))
                .map(InstalledSoftwareResponse::from)
                .orElseThrow(() -> new InstalledSoftwareNotFoundException(id.toString()));
    }
}
