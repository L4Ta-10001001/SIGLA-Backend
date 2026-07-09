package com.sigla.sigla_backend.inventory.application.installedsoftware.usecase;

import com.sigla.sigla_backend.inventory.domain.exception.EquipmentNotComputerException;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentNotValidException;
import com.sigla.sigla_backend.inventory.domain.model.EquipmentCategoryType;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentCategoryRepository;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class InstalledSoftwareValidator {

    private final EquipmentRepository equipmentRepository;
    private final EquipmentCategoryRepository categoryRepository;

    public InstalledSoftwareValidator(EquipmentRepository equipmentRepository,
                                      EquipmentCategoryRepository categoryRepository) {
        this.equipmentRepository = equipmentRepository;
        this.categoryRepository = categoryRepository;
    }

    public EquipmentId validateComputerEquipment(UUID equipmentUuid) {
        var equipmentId = EquipmentId.of(equipmentUuid);
        var equipment = equipmentRepository.findById(equipmentId)
                .orElseThrow(() -> new EquipmentNotValidException(equipmentUuid));

        var category = categoryRepository.findById(equipment.categoryId())
                .orElseThrow(() -> new EquipmentNotValidException(equipmentUuid));

        if (category.type() != EquipmentCategoryType.COMPUTER) {
            throw new EquipmentNotComputerException(equipmentUuid);
        }

        return equipmentId;
    }
}
