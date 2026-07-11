package com.sigla.sigla_backend.inventory.application.equipmentcategory.usecase;

import com.sigla.sigla_backend.inventory.application.equipmentcategory.command.UpdateEquipmentCategoryCommand;
import com.sigla.sigla_backend.inventory.application.equipmentcategory.dto.EquipmentCategoryResponse;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentCategoryAlreadyExistsException;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentCategoryNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentCategoryRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryName;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateEquipmentCategoryUseCase {

    private final EquipmentCategoryRepository repository;

    public UpdateEquipmentCategoryUseCase(EquipmentCategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public EquipmentCategoryResponse execute(UpdateEquipmentCategoryCommand command) {
        var categoryId = EquipmentCategoryId.of(command.id());
        var category = repository.findById(categoryId)
                .orElseThrow(() -> new EquipmentCategoryNotFoundException(command.id().toString()));

        if (repository.existsByNameExcludingId(new EquipmentCategoryName(command.name()), categoryId)) {
            throw new EquipmentCategoryAlreadyExistsException(command.name());
        }

        category.update(command.name(), command.description(), command.type(), command.supportsSoftware());
        return EquipmentCategoryResponse.from(repository.save(category));
    }
}
