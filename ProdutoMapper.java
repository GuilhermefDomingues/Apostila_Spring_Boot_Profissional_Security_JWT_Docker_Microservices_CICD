package com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.mapper;

import com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.dto.ProdutoSaidaDto;
import com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.model.Produto;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {

    public ProdutoSaidaDto paraSaida(Produto produto) {
        return new ProdutoSaidaDto(produto.id(), produto.nome(), produto.preco());
    }
}
