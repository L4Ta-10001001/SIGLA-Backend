package com.sigla.sigla_backend.incident.infrastructure.out.persistence.incidenttype;

import com.sigla.sigla_backend.incident.domain.model.IncidentType;
import com.sigla.sigla_backend.incident.domain.repository.IncidentTypeRepository;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeId;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentTypeName;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class IncidentTypePersistenceAdapter implements IncidentTypeRepository {

    private final IncidentTypeJpaRepository jpaRepository;
    private final JdbcTemplate jdbcTemplate;

    public IncidentTypePersistenceAdapter(IncidentTypeJpaRepository jpaRepository, JdbcTemplate jdbcTemplate) {
        this.jpaRepository = jpaRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public IncidentType save(IncidentType incidentType) {
        return IncidentTypePersistenceMapper.toDomain(
                jpaRepository.save(IncidentTypePersistenceMapper.toJpaEntity(incidentType)));
    }

    @Override
    public Optional<IncidentType> findById(IncidentTypeId id) {
        return jpaRepository.findById(id.value())
                .map(IncidentTypePersistenceMapper::toDomain);
    }

    @Override
    public List<IncidentType> findAll() {
        return jpaRepository.findAll().stream()
                .map(IncidentTypePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(IncidentTypeId id) {
        jpaRepository.deleteById(id.value());
    }

    @Override
    public boolean existsByName(IncidentTypeName name) {
        return jpaRepository.existsByName(name.value());
    }

    @Override
    public boolean existsByNameExcludingId(IncidentTypeName name, IncidentTypeId id) {
        return jpaRepository.existsByNameAndIdNot(name.value(), id.value());
    }

    @Override
    public boolean hasIncidents(IncidentTypeId id) {
        if (!tableExists("incidents")) {
            return false;
        }

        Boolean hasRecord = jdbcTemplate.queryForObject(
                "SELECT EXISTS (SELECT 1 FROM incidents WHERE type_id = ?)",
                Boolean.class,
                id.value()
        );

        return Boolean.TRUE.equals(hasRecord);
    }

    private boolean tableExists(String tableName) {
        Boolean exists = jdbcTemplate.queryForObject(
                """
                SELECT EXISTS (
                    SELECT 1
                    FROM information_schema.tables
                    WHERE table_schema = 'public'
                      AND table_name = ?
                )
                """,
                Boolean.class,
                tableName
        );

        return Boolean.TRUE.equals(exists);
    }
}
