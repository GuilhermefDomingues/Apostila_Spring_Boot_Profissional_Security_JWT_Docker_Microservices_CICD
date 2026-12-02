package com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.service;

import java.util.Optional;

import com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.dto.ProdutoSaidaDto;

public interface ProdutoService {

    Optional<ProdutoSaidaDto> buscarProduto(Long id);
}
