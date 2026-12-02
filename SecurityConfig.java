package com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/**").permitAll()
                        .anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults())
                .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService usuariosDeLaboratorio(
            PasswordEncoder encoder,
            @Value("${lab.security.user-password}") String senhaUsuario,
            @Value("${lab.security.admin-password}") String senhaAdmin) {
        var usuario = User.withUsername("aluno")
                .password(encoder.encode(senhaUsuario))
                .roles("USER")
                .build();
        var admin = User.withUsername("admin")
                .password(encoder.encode(senhaAdmin))
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(usuario, admin);
    }
}
