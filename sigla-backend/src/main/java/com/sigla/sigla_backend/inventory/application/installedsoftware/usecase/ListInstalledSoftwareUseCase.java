package com.sigla.sigla_backend.inventory.application.installedsoftware.usecase;

import com.sigla.sigla_backend.inventory.application.installedsoftware.dto.InstalledSoftwareResponse;
import com.sigla.sigla_backend.inventory.domain.repository.InstalledSoftwareRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListInstalledSoftwareUseCase {

    private final InstalledSoftwareRepository repository;

    public ListInstalledSoftwareUseCase(InstalledSoftwareRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<InstalledSoftwareResponse> execute() {
        return repository.findAll().stream()
                .map(InstalledSoftwareResponse::from)
                .toList();
    }
}
