package com.sigla.sigla_backend.auth.application.user.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.auth.application.user.command.ChangeUserRoleCommand;
import com.sigla.sigla_backend.auth.application.user.dto.UserResponse;
import com.sigla.sigla_backend.auth.domain.exception.UserNotFoundException;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.valueobject.UserId;
import com.sigla.sigla_backend.auth.domain.valueobject.UserRole;

@Service
public class ChangeUserRoleUseCase {

    private final UserRepository userRepository;

    public ChangeUserRoleUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponse execute(ChangeUserRoleCommand command) {
        var user = userRepository.findById(UserId.from(command.id()))
            .orElseThrow(() -> new UserNotFoundException(command.id()));

        user.changeRole(UserRole.from(command.role()));
        return UserResponse.from(userRepository.save(user));
    }
}
