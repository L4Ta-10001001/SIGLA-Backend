package com.sigla.sigla_backend.inventory.domain.model;

import com.sigla.sigla_backend.inventory.domain.valueobject.EquipmentId;
import com.sigla.sigla_backend.inventory.domain.valueobject.InstalledSoftwareId;
import com.sigla.sigla_backend.inventory.domain.valueobject.InstalledSoftwareName;
import com.sigla.sigla_backend.inventory.domain.valueobject.InstalledSoftwareVersion;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

import java.util.Objects;

public class InstalledSoftware {

    private final InstalledSoftwareId id;
    private EquipmentId equipmentId;
    private InstalledSoftwareName name;
    private InstalledSoftwareVersion version;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private InstalledSoftware(InstalledSoftwareId id, EquipmentId equipmentId, InstalledSoftwareName name,
                              InstalledSoftwareVersion version, DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador del software instalado es obligatorio");
        this.equipmentId = Objects.requireNonNull(equipmentId, "El equipo del software instalado es obligatorio");
        this.name = Objects.requireNonNull(name, "El nombre del software instalado es obligatorio");
        this.version = Objects.requireNonNull(version, "La version del software instalado es obligatoria");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion del software instalado es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion del software instalado es obligatoria");
    }

    public static InstalledSoftware create(EquipmentId equipmentId, String name, String version) {
        var now = DomainTimestamp.now();
        return new InstalledSoftware(
                InstalledSoftwareId.generate(),
                equipmentId,
                new InstalledSoftwareName(name),
                new InstalledSoftwareVersion(version),
                now,
                now
        );
    }

    public static InstalledSoftware restore(InstalledSoftwareId id, EquipmentId equipmentId, String name,
                                            String version, DomainTimestamp createdAt, DomainTimestamp updatedAt) {
        return new InstalledSoftware(
                id,
                equipmentId,
                new InstalledSoftwareName(name),
                new InstalledSoftwareVersion(version),
                createdAt,
                updatedAt
        );
    }

    public void update(EquipmentId equipmentId, String name, String version) {
        this.equipmentId = Objects.requireNonNull(equipmentId, "El equipo del software instalado es obligatorio");
        this.name = new InstalledSoftwareName(name);
        this.version = new InstalledSoftwareVersion(version);
        this.updatedAt = DomainTimestamp.now();
    }

    public InstalledSoftwareId id() { return id; }
    public EquipmentId equipmentId() { return equipmentId; }
    public InstalledSoftwareName name() { return name; }
    public InstalledSoftwareVersion version() { return version; }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}
