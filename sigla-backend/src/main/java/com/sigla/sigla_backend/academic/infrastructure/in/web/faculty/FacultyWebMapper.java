package com.sigla.sigla_backend.academic.infrastructure.in.web.faculty;

import java.util.UUID;

import com.sigla.sigla_backend.academic.application.faculty.command.CreateFacultyCommand;
import com.sigla.sigla_backend.academic.application.faculty.command.UpdateFacultyCommand;

public final class FacultyWebMapper {

    private FacultyWebMapper() {
    }

    public static CreateFacultyCommand toCommand(CreateFacultyRequest request) {
        return new CreateFacultyCommand(request.name());
    }

    public static UpdateFacultyCommand toCommand(UUID id, UpdateFacultyRequest request) {
        return new UpdateFacultyCommand(id, request.name());
    }
}
