package com.sigla.sigla_backend.auth.domain.model;

import java.util.Objects;

import com.sigla.sigla_backend.auth.domain.valueobject.Email;
import com.sigla.sigla_backend.auth.domain.valueobject.FirstName;
import com.sigla.sigla_backend.auth.domain.valueobject.LastName;
import com.sigla.sigla_backend.auth.domain.valueobject.PasswordHash;
import com.sigla.sigla_backend.auth.domain.valueobject.UserId;
import com.sigla.sigla_backend.auth.domain.valueobject.UserRole;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public class User {

    private final UserId id;
    private FirstName firstName;
    private LastName lastName;
    private Email email;
    private PasswordHash passwordHash;
    private UserRole role;
    private boolean enabled;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private User(
            UserId id,
            FirstName firstName,
            LastName lastName,
            Email email,
            PasswordHash passwordHash,
            UserRole role,
            boolean enabled,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador del usuario es obligatorio");
        this.firstName = Objects.requireNonNull(firstName, "El nombre del usuario es obligatorio");
        this.lastName = Objects.requireNonNull(lastName, "El apellido del usuario es obligatorio");
        this.email = Objects.requireNonNull(email, "El correo del usuario es obligatorio");
        this.passwordHash = Objects.requireNonNull(passwordHash, "La contrasena del usuario es obligatoria");
        this.role = Objects.requireNonNull(role, "El rol del usuario es obligatorio");
        this.enabled = enabled;
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion del usuario es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion del usuario es obligatoria");
    }

    public static User create(
            String firstName,
            String lastName,
            String email,
            String passwordHash,
            UserRole role,
            boolean enabled) {
        var now = DomainTimestamp.now();
        return new User(
            UserId.newId(),
            FirstName.of(firstName),
            LastName.of(lastName),
            Email.of(email),
            PasswordHash.of(passwordHash),
            role,
            enabled,
            now,
            now
        );
    }

    public static User restore(
            UserId id,
            String firstName,
            String lastName,
            String email,
            String passwordHash,
            UserRole role,
            boolean enabled,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        return new User(
            id,
            FirstName.of(firstName),
            LastName.of(lastName),
            Email.of(email),
            PasswordHash.of(passwordHash),
            role,
            enabled,
            createdAt,
            updatedAt
        );
    }

    public void update(String newFirstName, String newLastName, String newEmail) {
        this.firstName = FirstName.of(newFirstName);
        this.lastName = LastName.of(newLastName);
        this.email = Email.of(newEmail);
        this.updatedAt = DomainTimestamp.now();
    }

    public void changeRole(UserRole newRole) {
        this.role = Objects.requireNonNull(newRole, "El rol del usuario es obligatorio");
        this.updatedAt = DomainTimestamp.now();
    }

    public void enable() {
        this.enabled = true;
        this.updatedAt = DomainTimestamp.now();
    }

    public void disable() {
        this.enabled = false;
        this.updatedAt = DomainTimestamp.now();
    }

    public UserId id() {
        return id;
    }

    public FirstName firstName() {
        return firstName;
    }

    public LastName lastName() {
        return lastName;
    }

    public Email email() {
        return email;
    }

    public PasswordHash passwordHash() {
        return passwordHash;
    }

    public UserRole role() {
        return role;
    }

    public boolean enabled() {
        return enabled;
    }

    public DomainTimestamp createdAt() {
        return createdAt;
    }

    public DomainTimestamp updatedAt() {
        return updatedAt;
    }
}
