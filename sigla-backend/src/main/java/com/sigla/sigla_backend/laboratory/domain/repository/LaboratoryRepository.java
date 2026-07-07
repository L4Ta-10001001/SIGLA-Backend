package com.sigla.sigla_backend.laboratory.domain.repository;

import com.sigla.sigla_backend.laboratory.domain.model.Laboratory;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryType;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCode;
import com.sigla.sigla_backend.laboratory.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;

import java.util.List;
import java.util.Optional;

public interface LaboratoryRepository {
    Laboratory save(Laboratory laboratory);
    Optional<Laboratory> findById(LaboratoryId id);
    Optional<Laboratory> findByCode(LaboratoryCode code);
    List<Laboratory> findAll();
    List<Laboratory> findByFacultyId(FacultyId facultyId);
    List<Laboratory> findByStatus(LaboratoryStatus status);
    List<Laboratory> findByType(LaboratoryType type);
    void deleteById(LaboratoryId id);
    boolean existsByCode(LaboratoryCode code);
    boolean hasSchedulesOrSessions(LaboratoryId id);
    boolean hasWorkstations(LaboratoryId id);
    boolean hasEquipment(LaboratoryId id);
}
