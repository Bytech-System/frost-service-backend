package com.sistema.frost_service.application.service;

import com.sistema.frost_service.api.dto.BusinessUserDTORequest;
import com.sistema.frost_service.api.dto.BusinessUserDTOResponse;
import com.sistema.frost_service.api.mapper.BusinessUserMapper;
import com.sistema.frost_service.application.formatter.CNPJFormatter;
import com.sistema.frost_service.domain.model.BusinessUser;
import com.sistema.frost_service.exceptions.BusinessNotFoundException;
import com.sistema.frost_service.infrastructure.repository.BusinessUserRepository;
import com.sistema.frost_service.util.SecurityUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BusinessUserService {

    private final BusinessUserRepository repository;
    private final CNPJFormatter cnpjFormatter;

    public BusinessUserService(BusinessUserRepository repository, CNPJFormatter cnpjFormatter) {
        this.repository = repository;
        this.cnpjFormatter = cnpjFormatter;
    }

    // Criar usuário
    public BusinessUserDTOResponse addBusinessUser(BusinessUserDTORequest dto) {
        // Validar CNPJ
        String validCnpj = cnpjFormatter.toValidCNPJ(dto.getCnpj());
        dto.setCnpj(validCnpj);

        if (repository.existsByCnpj(validCnpj)) {
            throw new IllegalArgumentException("CNPJ já cadastrado!");
        }

        // Criar entidade e gerar hash/salt
        BusinessUser user = BusinessUserMapper.toEntity(dto);

        BusinessUser saved = repository.save(user);
        return BusinessUserMapper.toDto(saved);
    }

    // Listar todos
    public List<BusinessUserDTOResponse> findAllBusinessUsers() {
        return repository.findAll().stream()
                .map(BusinessUserMapper::toDto)
                .collect(Collectors.toList());
    }

    // Buscar por CNPJ
    public BusinessUserDTOResponse findByCnpj(String cnpj) {
        String validCnpj = cnpjFormatter.toValidCNPJ(cnpj);
        return repository.findByCnpj(validCnpj)
                .map(BusinessUserMapper::toDto)
                .orElseThrow(() -> new BusinessNotFoundException("Usuário com CNPJ " + cnpj + " não encontrado"));
    }

    // Editar por CNPJ
    public BusinessUserDTOResponse editBusinessUser(String cnpj, BusinessUserDTORequest dto) {
        String validCnpj = cnpjFormatter.toValidCNPJ(cnpj);
        BusinessUser existing = repository.findByCnpj(validCnpj)
                .orElseThrow(() -> new BusinessNotFoundException("Usuário com CNPJ " + cnpj + " não encontrado"));

        existing.setLegalName(dto.getLegalName());
        existing.setTradeName(dto.getTradeName());
        existing.setEmail(dto.getEmail());
        existing.setUsertype(dto.getUsertype());

        if (dto.getPasswordHash() != null && !dto.getPasswordHash().isEmpty()) {
            String salt = SecurityUtils.generateSalt();
            String hash = SecurityUtils.hashPassword(dto.getPasswordHash(), salt);
            existing.setSalt(salt);
            existing.setPasswordHash(hash);
        }

        BusinessUser updated = repository.save(existing);
        return BusinessUserMapper.toDto(updated);
    }

    // Deletar por CNPJ
    public void deleteBusinessUser(String cnpj) {
        String validCnpj = cnpjFormatter.toValidCNPJ(cnpj);
        BusinessUser existing = repository.findByCnpj(validCnpj)
                .orElseThrow(() -> new BusinessNotFoundException("Usuário com CNPJ " + cnpj + " não encontrado"));
        repository.delete(existing);
    }
}
