package com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.service.impl;

import java.util.Optional;

import com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.dto.ProdutoSaidaDto;
import com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.mapper.ProdutoMapper;
import com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.repository.ProdutoRepository;
import com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.service.ProdutoService;
import com.gui.java_basico_spring_boot_profissional_security_jwt_docker_microservices_cicd.validator.ProdutoValidator;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoValidator validator;
    private final ProdutoRepository repository;
    private final ProdutoMapper mapper;

    public ProdutoServiceImpl(ProdutoValidator validator, ProdutoRepository repository, ProdutoMapper mapper) {
        this.validator = validator;
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    @Cacheable(cacheNames = "produtos", condition = "#id != null", unless = "#result == null")
    public Optional<ProdutoSaidaDto> buscarProduto(Long id) {
        if (!validator.idValido(id)) {
            return Optional.empty();
        }
        return repository.buscarPorId(id).map(mapper::paraSaida);
    }
}
