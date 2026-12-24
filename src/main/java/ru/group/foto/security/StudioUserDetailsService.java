package ru.group.foto.security;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.group.foto.entity.Authentication;
import ru.group.foto.repository.AuthenticationRepository;

import java.util.List;
import java.util.Locale;

@Service
public class StudioUserDetailsService implements UserDetailsService {

    private final AuthenticationRepository authenticationRepository;

    public StudioUserDetailsService(AuthenticationRepository authenticationRepository) {
        this.authenticationRepository = authenticationRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Authentication auth = authenticationRepository.findByLogin(username.trim())
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        String normalizedRole = auth.getRoleAut() == null
                ? "CLIENT"
                : auth.getRoleAut().trim().toUpperCase(Locale.ROOT);
        String authority = normalizedRole.startsWith("ROLE_") ? normalizedRole : "ROLE_" + normalizedRole;

        return new User(
                auth.getLogin(),
                auth.getPasswordAut(),
                List.of(new SimpleGrantedAuthority(authority))
        );
    }
}