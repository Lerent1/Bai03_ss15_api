package org.example.bai03_ss15.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/")
                        .permitAll()

                        .anyRequest()
                        .authenticated()
                )

                .formLogin(Customizer.withDefaults())

                .logout(logout -> logout.permitAll());

        return http.build();
    }
}