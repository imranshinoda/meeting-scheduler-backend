package com.psb.meeting_scheduler.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.
        EnableWebSecurity;
import org.springframework.security.config.http.
        SessionCreationPolicy;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.
        UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.Customizer;
import com.psb.meeting_scheduler.security.JwtAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter
            jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {

        http
        .cors(Customizer.withDefaults())     
        .csrf(csrf ->
                    csrf.disable())

            .sessionManagement(
                    session ->
                            session
                                    .sessionCreationPolicy(
                                            SessionCreationPolicy.STATELESS))

            .authorizeHttpRequests(auth ->
                    auth
                    		.requestMatchers(HttpMethod.OPTIONS, "/**")
                    		.permitAll()
                    
                            .requestMatchers(
                                    "/api/auth/login",
                                    "/swagger-ui/**",
                                    "/v3/api-docs/**",
                                    "/health")
                            .permitAll()

                            .requestMatchers(
                                    "/admin/**")
                            .hasRole("ADMIN")

                            .anyRequest()
                            .authenticated())

            .addFilterBefore(
                    jwtFilter,
                    UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}