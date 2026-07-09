package com.sigla.sigla_backend.inventory.application.equipment.usecase;

import com.sigla.sigla_backend.inventory.application.equipment.dto.EquipmentResponse;
import com.sigla.sigla_backend.inventory.domain.exception.EquipmentNotFoundException;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class GetEquipmentUseCase {

    private final EquipmentRepository repository;

    public GetEquipmentUseCase(EquipmentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public EquipmentResponse execute(UUID id) {
        return repository.findById(EquipmentId.of(id))
                .map(EquipmentResponse::from)
                .orElseThrow(() -> new EquipmentNotFoundException(id.toString()));
    }
}
