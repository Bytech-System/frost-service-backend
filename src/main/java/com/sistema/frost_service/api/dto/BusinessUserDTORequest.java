package com.sistema.frost_service.api.dto;

import com.sistema.frost_service.domain.enums.USERTYPE;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BusinessUserDTORequest {

    @Email
    @NotBlank(message = "E-mail cannot be empty!")
    private String email;

    @NotBlank(message = "CNPJ cannot be empty")
    private String cnpj;

    @NotBlank(message = "Legal name cannot be empty")
    private String legalName;

    @NotBlank(message = "Trade name cannot be empty")
    private String tradeName;

    @NotBlank(message = "Password cannot be empty!")
    private String passwordHash;

    @NotNull(message = "User type cannot be empty!")
    private USERTYPE usertype;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public USERTYPE getUsertype() {
        return usertype;
    }

    public void setUsertype(USERTYPE usertype) {
        this.usertype = usertype;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getLegalName() {
        return legalName;
    }

    public void setLegalName(String legalName) {
        this.legalName = legalName;
    }

    public String getTradeName() {
        return tradeName;
    }

    public void setTradeName(String tradeName) {
        this.tradeName = tradeName;
    }
}
