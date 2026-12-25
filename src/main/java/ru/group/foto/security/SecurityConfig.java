package ru.group.foto.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
                .exceptionHandling(ex -> ex
                        .defaultAuthenticationEntryPointFor(
                                new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED),
                                req -> req.getRequestURI().startsWith("/api/")
                        )
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/auth/login",
                                "/api/auth/register",
                                "/api/auth/register/confirm",
                                "/api/auth/forgot-password",
                                "/api/auth/reset-password",
                                "/api/users/*/profile",
                                "/api/schedules/**"
                        ).permitAll()
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/locations/catalog",
                                "/api/services/catalog",
                                "/api/portfolios/catalog",
                                "/api/portfolio-topics",
                                "/api/topics",
                                "/api/bookings/available-photographers",
                                "/api/bookings/available-locations",
                                "/api/bookings/props",
                                "/api/bookings/services",
                                "/api/bookings/calculate-price",
                                "/photos/**"
                        ).permitAll()
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/portfolios/**",
                                "/api/portfolio-photos/**"
                        ).hasAnyRole("PHOTOGRAPHER", "ADMIN")
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/portfolios/**",
                                "/api/portfolio-photos/**"
                        ).hasAnyRole("PHOTOGRAPHER", "ADMIN")
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/portfolios/**",
                                "/api/portfolio-photos/**"
                        ).hasAnyRole("PHOTOGRAPHER", "ADMIN")
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/bookings/photographer/**"
                        ).hasAnyRole("PHOTOGRAPHER", "ADMIN")
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/bookings/complete-past"
                        ).hasRole("ADMIN")
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/bookings/**"
                        ).hasRole("ADMIN")
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/bookings/**"
                        ).hasRole("ADMIN")
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        .requestMatchers("/api/photographer/**").hasAnyRole("PHOTOGRAPHER", "ADMIN")
                        .requestMatchers("/api/**").hasAnyRole("CLIENT", "PHOTOGRAPHER", "ADMIN")
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}