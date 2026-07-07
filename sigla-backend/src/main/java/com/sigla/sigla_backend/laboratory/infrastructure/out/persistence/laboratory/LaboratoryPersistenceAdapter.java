package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.laboratory;

import com.sigla.sigla_backend.laboratory.domain.model.Laboratory;
import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCode;
import com.sigla.sigla_backend.laboratory.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryCategoryId;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class LaboratoryPersistenceAdapter implements LaboratoryRepository {

    private final LaboratoryJpaRepository jpaRepository;
    private final JdbcTemplate jdbcTemplate;

    public LaboratoryPersistenceAdapter(LaboratoryJpaRepository jpaRepository, JdbcTemplate jdbcTemplate) {
        this.jpaRepository = jpaRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Laboratory save(Laboratory laboratory) {
        return LaboratoryPersistenceMapper.toDomain(
                jpaRepository.save(LaboratoryPersistenceMapper.toJpaEntity(laboratory)));
    }

    @Override
    public Optional<Laboratory> findById(LaboratoryId id) {
        return jpaRepository.findById(id.value())
                .map(LaboratoryPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Laboratory> findByCode(LaboratoryCode code) {
        return jpaRepository.findByCode(code.value())
                .map(LaboratoryPersistenceMapper::toDomain);
    }

    @Override
    public List<Laboratory> findAll() {
        return jpaRepository.findAll().stream()
                .map(LaboratoryPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Laboratory> findByFacultyId(FacultyId facultyId) {
        return jpaRepository.findByFacultyId(facultyId.value()).stream()
                .map(LaboratoryPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Laboratory> findByCategoryId(LaboratoryCategoryId categoryId) {
        return jpaRepository.findByCategoryId(categoryId.value()).stream()
                .map(LaboratoryPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Laboratory> findByStatus(LaboratoryStatus status) {
        return jpaRepository.findByStatus(status).stream()
                .map(LaboratoryPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(LaboratoryId id) {
        jpaRepository.deleteById(id.value());
    }

    @Override
    public boolean existsByCode(LaboratoryCode code) {
        return jpaRepository.existsByCode(code.value());
    }

    @Override
    public boolean hasSchedulesOrSessions(LaboratoryId id) {
        if (hasRelatedRecord("base_schedules", "laboratory_id", id)) {
            return true;
        }

        return hasRelatedRecord("sessions", "laboratory_id", id);
    }

    @Override
    public boolean hasWorkstations(LaboratoryId id) {
        return hasRelatedRecord("workstations", "laboratory_id", id);
    }

    @Override
    public boolean hasEquipment(LaboratoryId id) {
        return hasRelatedRecord("equipment", "laboratory_id", id);
    }

    private boolean hasRelatedRecord(String tableName, String columnName, LaboratoryId id) {
        if (!tableExists(tableName)) {
            return false;
        }

        Boolean hasRecord = jdbcTemplate.queryForObject(
                "SELECT EXISTS (SELECT 1 FROM " + tableName + " WHERE " + columnName + " = ?)",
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
