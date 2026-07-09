package com.sigla.sigla_backend.laboratory.domain.repository;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryCategory;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryName;

import java.util.List;
import java.util.Optional;

public interface LaboratoryCategoryRepository {
    LaboratoryCategory save(LaboratoryCategory category);
    Optional<LaboratoryCategory> findById(LaboratoryCategoryId id);
    List<LaboratoryCategory> findAll();
    void deleteById(LaboratoryCategoryId id);
    boolean existsByName(LaboratoryCategoryName name);
    boolean existsByNameExcludingId(LaboratoryCategoryName name, LaboratoryCategoryId id);
    boolean hasLaboratories(LaboratoryCategoryId id);
}
