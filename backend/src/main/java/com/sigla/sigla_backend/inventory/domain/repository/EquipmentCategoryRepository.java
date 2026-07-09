package com.sigla.sigla_backend.inventory.domain.repository;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentCategory;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryName;

import java.util.List;
import java.util.Optional;

public interface EquipmentCategoryRepository {
    EquipmentCategory save(EquipmentCategory category);
    Optional<EquipmentCategory> findById(EquipmentCategoryId id);
    List<EquipmentCategory> findAll();
    void deleteById(EquipmentCategoryId id);
    boolean existsByName(EquipmentCategoryName name);
    boolean existsByNameExcludingId(EquipmentCategoryName name, EquipmentCategoryId id);
    boolean hasEquipment(EquipmentCategoryId id);
}
