package com.sigla.sigla_backend.auth.infrastructure.out.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.valueobject.Email;

@Service
public class PersistentUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public PersistentUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var user = userRepository.findByEmail(Email.of(username))
                .orElseThrow(() -> new UsernameNotFoundException("No se encontro el usuario"));

        return new org.springframework.security.core.userdetails.User(
                user.email().value(),
                user.passwordHash().value(),
                user.enabled(),
                true,
                true,
                true,
                List.of(new SimpleGrantedAuthority("ROLE_" + user.role().name())));
    }
}
