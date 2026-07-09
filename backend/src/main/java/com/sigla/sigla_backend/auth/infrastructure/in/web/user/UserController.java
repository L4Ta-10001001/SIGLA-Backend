package com.sigla.sigla_backend.auth.infrastructure.in.web.user;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.sigla.sigla_backend.auth.domain.valueobject.UserRole;
import com.sigla.sigla_backend.auth.application.userimage.dto.UserImageResponse;
import com.sigla.sigla_backend.auth.application.userimage.usecase.DeleteUserImageUseCase;
import com.sigla.sigla_backend.auth.application.userimage.usecase.GetUserImageUseCase;
import com.sigla.sigla_backend.auth.application.userimage.usecase.UploadUserImageUseCase;
import com.sigla.sigla_backend.auth.application.user.dto.UserResponse;
import com.sigla.sigla_backend.auth.application.user.usecase.ChangeUserRoleUseCase;
import com.sigla.sigla_backend.auth.application.user.usecase.CreateUserUseCase;
import com.sigla.sigla_backend.auth.application.user.usecase.DeleteUserUseCase;
import com.sigla.sigla_backend.auth.application.user.usecase.DisableUserUseCase;
import com.sigla.sigla_backend.auth.application.user.usecase.EnableUserUseCase;
import com.sigla.sigla_backend.auth.application.user.usecase.GetUserUseCase;
import com.sigla.sigla_backend.auth.application.user.usecase.ListUsersUseCase;
import com.sigla.sigla_backend.auth.application.user.usecase.UpdateUserUseCase;
import com.sigla.sigla_backend.shared.infrastructure.in.web.MultipartImageMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final GetUserUseCase getUserUseCase;
    private final ListUsersUseCase listUsersUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final ChangeUserRoleUseCase changeUserRoleUseCase;
    private final EnableUserUseCase enableUserUseCase;
    private final DisableUserUseCase disableUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;
    private final UploadUserImageUseCase uploadUserImageUseCase;
    private final GetUserImageUseCase getUserImageUseCase;
    private final DeleteUserImageUseCase deleteUserImageUseCase;

    public UserController(
            CreateUserUseCase createUserUseCase,
            GetUserUseCase getUserUseCase,
            ListUsersUseCase listUsersUseCase,
            UpdateUserUseCase updateUserUseCase,
            ChangeUserRoleUseCase changeUserRoleUseCase,
            EnableUserUseCase enableUserUseCase,
            DisableUserUseCase disableUserUseCase,
            DeleteUserUseCase deleteUserUseCase,
            UploadUserImageUseCase uploadUserImageUseCase,
            GetUserImageUseCase getUserImageUseCase,
            DeleteUserImageUseCase deleteUserImageUseCase) {
        this.createUserUseCase = createUserUseCase;
        this.getUserUseCase = getUserUseCase;
        this.listUsersUseCase = listUsersUseCase;
        this.updateUserUseCase = updateUserUseCase;
        this.changeUserRoleUseCase = changeUserRoleUseCase;
        this.enableUserUseCase = enableUserUseCase;
        this.disableUserUseCase = disableUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
        this.uploadUserImageUseCase = uploadUserImageUseCase;
        this.getUserImageUseCase = getUserImageUseCase;
        this.deleteUserImageUseCase = deleteUserImageUseCase;
    }

    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody CreateUserRequest request) {
        UserResponse response = createUserUseCase.execute(UserWebMapper.toCommand(request));
        return ResponseEntity
            .created(URI.create("/api/v1/users/" + response.id()))
            .body(response);
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> findAll(@RequestParam(required = false) UserRole role) {
        return ResponseEntity.ok(listUsersUseCase.execute(role));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(getUserUseCase.execute(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateUserRequest request) {
        return ResponseEntity.ok(updateUserUseCase.execute(UserWebMapper.toCommand(id, request)));
    }

    @PatchMapping("/{id}/role")
    public ResponseEntity<UserResponse> changeRole(
            @PathVariable UUID id,
            @Valid @RequestBody ChangeUserRoleRequest request) {
        return ResponseEntity.ok(changeUserRoleUseCase.execute(UserWebMapper.toCommand(id, request)));
    }

    @PatchMapping("/{id}/enable")
    public ResponseEntity<UserResponse> enable(@PathVariable UUID id) {
        return ResponseEntity.ok(enableUserUseCase.execute(id));
    }

    @PatchMapping("/{id}/disable")
    public ResponseEntity<UserResponse> disable(@PathVariable UUID id) {
        return ResponseEntity.ok(disableUserUseCase.execute(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        deleteUserUseCase.execute(id);
        return ResponseEntity.ok("Usuario eliminado correctamente");
    }

    @PostMapping("/{id}/image")
    public ResponseEntity<UserImageResponse> uploadImage(
            @PathVariable UUID id,
            @RequestPart("file") MultipartFile file) {
        return ResponseEntity.ok(uploadUserImageUseCase.execute(id, MultipartImageMapper.toImageUpload(file)));
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<UserImageResponse> getImage(@PathVariable UUID id) {
        return ResponseEntity.ok(getUserImageUseCase.execute(id));
    }

    @DeleteMapping("/{id}/image")
    public ResponseEntity<String> deleteImage(@PathVariable UUID id) {
        deleteUserImageUseCase.execute(id);
        return ResponseEntity.ok("Imagen de usuario eliminada correctamente");
    }
}
