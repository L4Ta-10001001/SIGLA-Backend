package com.sigla.sigla_backend.inventory.application.workstation.usecase;

import com.sigla.sigla_backend.inventory.application.workstation.command.CreateWorkstationCommand;
import com.sigla.sigla_backend.inventory.application.workstation.dto.WorkstationResponse;
import com.sigla.sigla_backend.inventory.domain.exception.LaboratoryCapacityExceededException;
import com.sigla.sigla_backend.inventory.domain.exception.LaboratoryNotValidException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationAlreadyExistsException;
import com.sigla.sigla_backend.inventory.domain.exception.WorkstationPositionAlreadyOccupiedException;
import com.sigla.sigla_backend.inventory.domain.model.Workstation;
import com.sigla.sigla_backend.inventory.domain.repository.WorkstationRepository;
import com.sigla.sigla_backend.inventory.domain.service.LaboratoryChecker;
import com.sigla.sigla_backend.inventory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.inventory.domain.valueobject.WorkstationCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateWorkstationUseCase {

    private final WorkstationRepository repository;
    private final LaboratoryChecker laboratoryChecker;

    public CreateWorkstationUseCase(WorkstationRepository repository, LaboratoryChecker laboratoryChecker) {
        this.repository = repository;
        this.laboratoryChecker = laboratoryChecker;
    }

    @Transactional
    public WorkstationResponse execute(CreateWorkstationCommand command) {
        if (repository.existsByCode(new WorkstationCode(command.code()))) {
            throw new WorkstationAlreadyExistsException(command.code());
        }

        var laboratoryId = LaboratoryId.of(command.laboratoryId());
        if (!laboratoryChecker.existsLaboratory(laboratoryId)) {
            throw new LaboratoryNotValidException(command.laboratoryId());
        }
        if (repository.existsByLaboratoryPosition(laboratoryId, command.rowNumber(), command.columnNumber())) {
            throw new WorkstationPositionAlreadyOccupiedException(command.rowNumber(), command.columnNumber());
        }
        var capacity = laboratoryChecker.getCapacity(laboratoryId);
        if (repository.findByLaboratoryId(laboratoryId).size() >= capacity) {
            throw new LaboratoryCapacityExceededException(capacity);
        }

        var workstation = Workstation.create(
                laboratoryId,
                command.code(),
                command.rowNumber(),
                command.columnNumber()
        );

        return WorkstationResponse.from(repository.save(workstation));
    }
}
