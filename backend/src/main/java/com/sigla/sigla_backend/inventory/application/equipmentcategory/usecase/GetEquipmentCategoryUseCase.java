package com.sigla.sigla_backend.inventory.application.equipmentcategory.usecase;

import com.sigla.sigla_backend.inventory.application.equipmentcategory.dto.EquipmentCategoryResponse;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentCategoryNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentCategoryRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentCategoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class GetEquipmentCategoryUseCase {

    private final EquipmentCategoryRepository repository;

    public GetEquipmentCategoryUseCase(EquipmentCategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public EquipmentCategoryResponse execute(UUID id) {
        return repository.findById(EquipmentCategoryId.of(id))
                .map(EquipmentCategoryResponse::from)
                .orElseThrow(() -> new EquipmentCategoryNotFoundException(id.toString()));
    }
}
