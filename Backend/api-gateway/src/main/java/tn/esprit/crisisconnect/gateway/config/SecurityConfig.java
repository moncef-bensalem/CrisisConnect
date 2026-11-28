package tn.esprit.crisisconnect.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

/**
 * Sécurité centralisée : la Gateway valide le jeton JWT émis par Keycloak.
 * Séance 4 : tout est ouvert (permitAll) pour faciliter les tests.
 * Séance 8 : remplacer permitAll() par authenticated() + règles par rôle
 * (CITOYEN, BENEVOLE, COORDINATEUR, ADMIN).
 */
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(ex -> ex.anyExchange().permitAll())
                .build();
    }
}
