package com.sigla.sigla_backend.incident.application.incident.usecase;

import com.sigla.sigla_backend.incident.application.incident.command.CreateIncidentCommand;
import com.sigla.sigla_backend.incident.application.incident.dto.IncidentResponse;
import com.sigla.sigla_backend.incident.domain.exception.IncidentAlreadyExistsException;
import com.sigla.sigla_backend.incident.domain.model.Incident;
import com.sigla.sigla_backend.incident.domain.repository.IncidentRepository;
import com.sigla.sigla_backend.incident.domain.valueobject.InstitutionalEmail;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentCode;
import com.sigla.sigla_backend.incident.domain.valueobject.LaboratoryId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateIncidentUseCase {

    private final IncidentRepository repository;
    private final IncidentValidator validator;

    public CreateIncidentUseCase(IncidentRepository repository, IncidentValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Transactional
    public IncidentResponse execute(CreateIncidentCommand command) {
        if (repository.existsByCode(new IncidentCode(command.code()))) {
            throw new IncidentAlreadyExistsException(command.code());
        }

        var laboratoryId = LaboratoryId.of(command.laboratoryId());
        validator.validateLaboratory(laboratoryId);
        var typeId = validator.validateType(command.typeId());
        var equipmentId = validator.validateEquipment(command.equipmentId(), laboratoryId);
        var workstationId = validator.validateWorkstation(command.workstationId(), laboratoryId);
        var institutionalEmail = command.institutionalEmail() == null || command.institutionalEmail().isBlank()
                ? null
                : new InstitutionalEmail(command.institutionalEmail());

        var incident = Incident.create(
                laboratoryId,
                equipmentId,
                workstationId,
                typeId,
                command.code(),
                command.description(),
                command.severity(),
                command.priority(),
                institutionalEmail,
                command.reportKind()
        );

        return IncidentResponse.from(repository.save(incident));
    }
}
