package com.sigla.sigla_backend.inventory.application.equipmentcategory.usecase;

import com.sigla.sigla_backend.inventory.domain.exception.EquipmentCategoryHasEquipmentException;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentCategoryNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentCategoryRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class DeleteEquipmentCategoryUseCase {

    private final EquipmentCategoryRepository repository;

    public DeleteEquipmentCategoryUseCase(EquipmentCategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(UUID id) {
        var categoryId = EquipmentCategoryId.of(id);
        if (repository.findById(categoryId).isEmpty()) {
            throw new EquipmentCategoryNotFoundException(id.toString());
        }
        if (repository.hasEquipment(categoryId)) {
            throw new EquipmentCategoryHasEquipmentException(id.toString());
        }

        repository.deleteById(categoryId);
    }
}
