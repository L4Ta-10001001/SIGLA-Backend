package com.sigla.sigla_backend.incident.infrastructure.out.persistence.incident;

import com.sigla.sigla_backend.incident.domain.model.Incident;
import com.sigla.sigla_backend.incident.domain.repository.IncidentRepository;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentCode;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentId;
import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class IncidentPersistenceAdapter implements IncidentRepository {

    private final IncidentJpaRepository jpaRepository;

    public IncidentPersistenceAdapter(IncidentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Incident save(Incident incident) {
        return IncidentPersistenceMapper.toDomain(
                jpaRepository.save(IncidentPersistenceMapper.toJpaEntity(incident)));
    }

    @Override
    public Optional<Incident> findById(IncidentId id) {
        return jpaRepository.findById(id.value())
                .map(IncidentPersistenceMapper::toDomain);
    }

    @Override
    public List<Incident> findAll() {
        return jpaRepository.findAll().stream()
                .map(IncidentPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Incident> findByLaboratoryId(LaboratoryId laboratoryId) {
        return jpaRepository.findByLaboratoryId(laboratoryId.value()).stream()
                .map(IncidentPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsByCode(IncidentCode code) {
        return jpaRepository.existsByCode(code.value());
    }

    @Override
    public boolean existsByCodeExcludingId(IncidentCode code, IncidentId id) {
        return jpaRepository.existsByCodeAndIdNot(code.value(), id.value());
    }
}
