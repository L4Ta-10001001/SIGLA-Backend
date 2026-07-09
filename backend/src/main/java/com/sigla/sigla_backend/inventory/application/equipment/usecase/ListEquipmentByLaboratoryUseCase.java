package com.sigla.sigla_backend.inventory.application.equipment.usecase;

import com.sigla.sigla_backend.inventory.application.equipment.dto.EquipmentResponse;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ListEquipmentByLaboratoryUseCase {

    private final EquipmentRepository repository;

    public ListEquipmentByLaboratoryUseCase(EquipmentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<EquipmentResponse> execute(UUID laboratoryId) {
        return repository.findByLaboratoryId(LaboratoryId.of(laboratoryId)).stream()
                .map(EquipmentResponse::from)
                .toList();
    }
}
