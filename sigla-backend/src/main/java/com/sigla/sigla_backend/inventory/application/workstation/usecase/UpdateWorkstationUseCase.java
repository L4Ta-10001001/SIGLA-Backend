package com.sigla.sigla_backend.inventory.application.workstation.usecase;

import com.sigla.sigla_backend.inventory.application.workstation.command.UpdateWorkstationCommand;
import com.sigla.sigla_backend.inventory.application.workstation.dto.WorkstationResponse;
import com.sigla.sigla_backend.inventory.domain.exception.LaboratoryNotValidException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationAlreadyExistsException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationNotFoundException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationPositionAlreadyOccupiedException;
import com.sigla.sigla_backend.inventory.domain.repository.WorkstationRepository;
import com.sigla.sigla_backend.inventory.domain.service.LaboratoryChecker;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationCode;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateWorkstationUseCase {

    private final WorkstationRepository repository;
    private final LaboratoryChecker laboratoryChecker;

    public UpdateWorkstationUseCase(WorkstationRepository repository, LaboratoryChecker laboratoryChecker) {
        this.repository = repository;
        this.laboratoryChecker = laboratoryChecker;
    }

    @Transactional
    public WorkstationResponse execute(UpdateWorkstationCommand command) {
        var workstationId = WorkstationId.of(command.id());
        var workstation = repository.findById(workstationId)
                .orElseThrow(() -> new WorkstationNotFoundException(command.id().toString()));

        if (repository.existsByCodeExcludingId(new WorkstationCode(command.code()), workstationId)) {
            throw new WorkstationAlreadyExistsException(command.code());
        }

        var laboratoryId = LaboratoryId.of(command.laboratoryId());
        if (!laboratoryChecker.existsLaboratory(laboratoryId)) {
            throw new LaboratoryNotValidException(command.laboratoryId());
        }
        if (repository.existsByLaboratoryPositionExcludingId(
                laboratoryId, command.rowNumber(), command.columnNumber(), workstationId)) {
            throw new WorkstationPositionAlreadyOccupiedException(command.rowNumber(), command.columnNumber());
        }

        workstation.update(laboratoryId, command.code(), command.rowNumber(), command.columnNumber());
        return WorkstationResponse.from(repository.save(workstation));
    }
}
