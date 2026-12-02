package com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.validator;

import org.springframework.stereotype.Component;

@Component
public class ProdutoValidator {

    public boolean idValido(Long id) {
        return id != null && id > 0;
    }
}
