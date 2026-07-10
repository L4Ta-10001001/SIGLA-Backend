package com.sigla.sigla_backend.laboratory.domain.repository;

import com.sigla.sigla_backend.laboratory.domain.model.Building;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.BuildingName;

import java.util.List;
import java.util.Optional;

public interface BuildingRepository {
    Building save(Building building);
    Optional<Building> findById(BuildingId id);
    List<Building> findAll();
    void deleteById(BuildingId id);
    boolean existsByName(BuildingName name);
    boolean existsByNameExcludingId(BuildingName name, BuildingId id);
    boolean hasLaboratories(BuildingId id);
}
