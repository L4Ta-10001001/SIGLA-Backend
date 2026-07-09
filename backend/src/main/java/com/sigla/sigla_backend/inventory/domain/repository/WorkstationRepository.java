package com.sigla.sigla_backend.inventory.domain.repository;

import com.sigla.sigla_backend.inventory.domain.model.Workstation;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationCode;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;

import java.util.List;
import java.util.Optional;

public interface WorkstationRepository {
    Workstation save(Workstation workstation);
    Optional<Workstation> findById(WorkstationId id);
    List<Workstation> findAll();
    List<Workstation> findByLaboratoryId(LaboratoryId laboratoryId);
    void deleteById(WorkstationId id);
    boolean existsByCode(WorkstationCode code);
    boolean existsByCodeExcludingId(WorkstationCode code, WorkstationId id);
    boolean existsByLaboratoryPosition(LaboratoryId laboratoryId, int rowNumber, int columnNumber);
    boolean existsByLaboratoryPositionExcludingId(LaboratoryId laboratoryId, int rowNumber, int columnNumber,
                                                  WorkstationId id);
}
