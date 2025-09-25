package com.sistema.frost_service.api.controller;

import com.sistema.frost_service.api.dto.BusinessUserDTORequest;
import com.sistema.frost_service.api.dto.BusinessUserDTOResponse;
import com.sistema.frost_service.application.service.BusinessUserService;
import com.sistema.frost_service.exceptions.BusinessNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/business-users")
@CrossOrigin(origins = "http://localhost:3000/")
public class BusinessUserController {

    private final BusinessUserService businessUserService;

    public BusinessUserController(BusinessUserService businessUserService) {
        this.businessUserService = businessUserService;
    }

    // Criar usuário
    @PostMapping
    public ResponseEntity<BusinessUserDTOResponse> addBusinessUser(@RequestBody @Valid BusinessUserDTORequest dto) {
        BusinessUserDTOResponse created = businessUserService.addBusinessUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // Listar todos usuários
    @GetMapping
    public ResponseEntity<List<BusinessUserDTOResponse>> findAllBusinessUsers() {
        List<BusinessUserDTOResponse> list = businessUserService.findAllBusinessUsers();
        return ResponseEntity.ok(list);
    }

    // Buscar usuário por CNPJ
    @GetMapping("/{cnpj}")
    public ResponseEntity<BusinessUserDTOResponse> findByCnpj(@PathVariable String cnpj) {
        try {
            BusinessUserDTOResponse dto = businessUserService.findByCnpj(cnpj);
            return ResponseEntity.ok(dto);
        } catch (BusinessNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Editar usuário por CNPJ
    @PutMapping("/{cnpj}")
    public ResponseEntity<BusinessUserDTOResponse> editBusinessUser(
            @PathVariable String cnpj,
            @RequestBody @Valid BusinessUserDTORequest dto) {
        try {
            BusinessUserDTOResponse updated = businessUserService.editBusinessUser(cnpj, dto);
            return ResponseEntity.ok(updated);
        } catch (BusinessNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Deletar usuário por CNPJ
    @DeleteMapping("/{cnpj}")
    public ResponseEntity<Void> deleteBusinessUser(@PathVariable String cnpj) {
        try {
            businessUserService.deleteBusinessUser(cnpj);
            return ResponseEntity.ok().build();
        } catch (BusinessNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
