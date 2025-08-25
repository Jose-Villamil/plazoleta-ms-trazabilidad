package com.plazoleta.ms_trazabilidad.infrastructure.configuration.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.authorization.AuthorizationDecision;
import jakarta.servlet.http.HttpServletRequest;

@Configuration
public class SecurityConfig {

    private final String internalToken;

    public SecurityConfig(@org.springframework.beans.factory.annotation.Value("${security.internal-token}") String internalToken) {
        this.internalToken = internalToken;
    }

    @Bean
    SecurityFilterChain filter(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(reg -> reg
                        .requestMatchers(HttpMethod.POST, "/api/v1/traces")
                        .access((authentication, context) -> {
                            HttpServletRequest req = context.getRequest();
                            String hdr = req.getHeader("X-Internal-Token");
                            boolean internalOk = hdr != null && hdr.equals(internalToken);
                            boolean jwtOk = authentication != null && authentication.get().isAuthenticated();
                            return new AuthorizationDecision(internalOk || jwtOk);
                        })
                        .requestMatchers(HttpMethod.GET, "/api/v1/traces/**")
                        .access((authentication, context) -> {
                            HttpServletRequest req = context.getRequest();
                            String hdr = req.getHeader("X-Internal-Token");
                            boolean ok = hdr != null && hdr.equals(internalToken);
                            return new AuthorizationDecision(ok);
                        })
                        .anyRequest().denyAll()
                )
                .build();
    }
}


