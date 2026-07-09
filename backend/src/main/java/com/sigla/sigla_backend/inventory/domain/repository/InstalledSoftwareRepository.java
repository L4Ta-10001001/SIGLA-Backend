package com.sigla.sigla_backend.inventory.domain.repository;

import com.sigla.sigla_backend.inventory.domain.model.InstalledSoftware;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.inventory.domain.valueobject.InstalledSoftwareId;

import java.util.List;
import java.util.Optional;

public interface InstalledSoftwareRepository {
    InstalledSoftware save(InstalledSoftware installedSoftware);
    Optional<InstalledSoftware> findById(InstalledSoftwareId id);
    List<InstalledSoftware> findAll();
    List<InstalledSoftware> findByEquipmentId(EquipmentId equipmentId);
    void deleteById(InstalledSoftwareId id);
}
