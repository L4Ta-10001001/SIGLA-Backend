package com.sigla.sigla_backend.inventory.application.equipmentcategory.usecase;

import com.sigla.sigla_backend.inventory.application.equipmentcategory.command.CreateEquipmentCategoryCommand;
import com.sigla.sigla_backend.inventory.application.equipmentcategory.dto.EquipmentCategoryResponse;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentCategoryAlreadyExistsException;
import com.sigla.sigla_backend.inventory.domain.model.EquipmentCategory;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentCategoryRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryName;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateEquipmentCategoryUseCase {

    private final EquipmentCategoryRepository repository;

    public CreateEquipmentCategoryUseCase(EquipmentCategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public EquipmentCategoryResponse execute(CreateEquipmentCategoryCommand command) {
        if (repository.existsByName(new EquipmentCategoryName(command.name()))) {
            throw new EquipmentCategoryAlreadyExistsException(command.name());
        }

        return EquipmentCategoryResponse.from(repository.save(
                EquipmentCategory.create(
                        command.name(),
                        command.description(),
                        command.type(),
                        command.supportsSoftware())));
    }
}
