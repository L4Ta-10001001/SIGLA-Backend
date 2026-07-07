package com.sigla.sigla_backend.inventory.application.equipmentcategory.usecase;

import com.sigla.sigla_backend.inventory.application.equipmentcategory.dto.EquipmentCategoryResponse;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentCategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListEquipmentCategoriesUseCase {

    private final EquipmentCategoryRepository repository;

    public ListEquipmentCategoriesUseCase(EquipmentCategoryRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<EquipmentCategoryResponse> execute() {
        return repository.findAll().stream()
                .map(EquipmentCategoryResponse::from)
                .toList();
    }
}
