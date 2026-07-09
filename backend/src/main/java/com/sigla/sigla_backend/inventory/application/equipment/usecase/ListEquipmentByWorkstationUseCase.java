package com.sigla.sigla_backend.inventory.application.equipment.usecase;

import com.sigla.sigla_backend.inventory.application.equipment.dto.EquipmentResponse;
import com.sigla.sigla_backend.inventory.domain.repository.EquipmentRepository;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ListEquipmentByWorkstationUseCase {

    private final EquipmentRepository repository;

    public ListEquipmentByWorkstationUseCase(EquipmentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<EquipmentResponse> execute(UUID workstationId) {
        return repository.findByWorkstationId(WorkstationId.of(workstationId)).stream()
                .map(EquipmentResponse::from)
                .toList();
    }
}
