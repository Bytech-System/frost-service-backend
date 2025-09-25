package com.sistema.frost_service.api.mapper;

import com.sistema.frost_service.api.dto.BusinessUserDTORequest;
import com.sistema.frost_service.api.dto.BusinessUserDTOResponse;
import com.sistema.frost_service.domain.model.BusinessUser;
import com.sistema.frost_service.util.SecurityUtils;
import org.springframework.stereotype.Component;

@Component
public class BusinessUserMapper {

    public static BusinessUserDTOResponse toDto(BusinessUser user) {
        if (user == null) return null;

        BusinessUserDTOResponse dto = new BusinessUserDTOResponse();
        dto.setCnpj(user.getCnpj());
        dto.setLegalName(user.getLegalName());
        dto.setTradeName(user.getTradeName());
        dto.setEmail(user.getEmail());
        dto.setUsertype(user.getUsertype());
        return dto;
    }

    public static BusinessUser toEntity(BusinessUserDTORequest dto) {
        if (dto == null) return null;

        BusinessUser user = new BusinessUser();
        user.setCnpj(dto.getCnpj());
        user.setLegalName(dto.getLegalName());
        user.setTradeName(dto.getTradeName());
        user.setEmail(dto.getEmail());
        user.setUsertype(dto.getUsertype());

        // Gerar salt e hash da senha
        String salt = SecurityUtils.generateSalt();
        String hash = SecurityUtils.hashPassword(dto.getPasswordHash(), salt);

        user.setSalt(salt);
        user.setPasswordHash(hash);

        return user;
    }
}
