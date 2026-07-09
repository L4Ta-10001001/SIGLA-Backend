package com.sigla.sigla_backend.scheduling.application.session.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.scheduling.application.session.command.RegisterTeacherAttendanceCommand;
import com.sigla.sigla_backend.scheduling.application.session.dto.SessionResponse;
import com.sigla.sigla_backend.scheduling.domain.exception.SessionNotFoundException;
import com.sigla.sigla_backend.scheduling.domain.repository.SessionRepository;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionId;

@Service
public class RegisterTeacherAttendanceUseCase {

    private final SessionRepository sessionRepository;

    public RegisterTeacherAttendanceUseCase(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Transactional
    public SessionResponse execute(RegisterTeacherAttendanceCommand command) {
        var session = sessionRepository.findById(SessionId.from(command.id()))
                .orElseThrow(() -> new SessionNotFoundException(command.id()));

        session.registerTeacherAttendance(command.teacherAttendance());
        return SessionResponse.from(sessionRepository.save(session));
    }
}
