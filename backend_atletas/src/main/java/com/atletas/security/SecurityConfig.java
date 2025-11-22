package com.atletas.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                // Para facilitar las pruebas (formularios simples, H2, etc.)
                .csrf(csrf -> csrf.disable())
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))

                // Autorización de rutas
                .authorizeHttpRequests(auth -> auth

                        // Frontend sencillo en /index.html y recursos estáticos
                        .requestMatchers("/", "/index.html", "/static/**").permitAll()

                        // APIs principales del sistema (abiertas en esta versión de pruebas)
                        .requestMatchers(
                                "/api/atletas/**",
                                "/api/entrenamientos/**",
                                "/api/planilla/**",
                                "/api/estadisticas/**",
                                "/api/export/**",
                                "/api/import/**",
                                "/api/auth/login"
                        ).permitAll()

                        // Swagger y consola H2
                        .requestMatchers(
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/h2-console/**"
                        ).permitAll()

                        // Cualquier otra ruta: autenticada
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}
