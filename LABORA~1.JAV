package com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.resource;

import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LaboratorioResource {

    @GetMapping("/public/status")
    public Map<String, String> status() {
        return Map.of("status", "ok");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/api/admin/status")
    public Map<String, String> statusAdmin() {
        return Map.of("status", "acesso administrativo liberado");
    }
}
