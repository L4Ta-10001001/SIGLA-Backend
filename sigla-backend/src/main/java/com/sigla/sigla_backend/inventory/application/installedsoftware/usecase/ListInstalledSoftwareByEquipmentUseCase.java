package com.sigla.sigla_backend.inventory.application.installedsoftware.usecase;

import com.sigla.sigla_backend.inventory.application.installedsoftware.dto.InstalledSoftwareResponse;
import com.sigla.sigla_backend.inventory.domain.repository.InstalledSoftwareRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ListInstalledSoftwareByEquipmentUseCase {

    private final InstalledSoftwareRepository repository;

    public ListInstalledSoftwareByEquipmentUseCase(InstalledSoftwareRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<InstalledSoftwareResponse> execute(UUID equipmentId) {
        return repository.findByEquipmentId(EquipmentId.of(equipmentId)).stream()
                .map(InstalledSoftwareResponse::from)
                .toList();
    }
}
