
package com.patrimonio.api.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.patrimonio.api.dto.PatrimonyCategoryRequestDTO;
import com.patrimonio.api.dto.PatrimonyCategoryResponseDTO;
import com.patrimonio.api.service.PatrimonyCategoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/categorias-patrimonio")
@RequiredArgsConstructor
public class PatrimonyCategoryController {

    private final PatrimonyCategoryService categoriaService;

    @GetMapping
    public ResponseEntity<List<PatrimonyCategoryResponseDTO>> listar() {
        return ResponseEntity.ok(categoriaService.listarTodas());
    }

    @PostMapping
    public ResponseEntity<PatrimonyCategoryResponseDTO> criar(@Valid @RequestBody PatrimonyCategoryRequestDTO dados, Authentication autenticacao) {

        validarAdministrador(autenticacao);

        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.criar(dados));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatrimonyCategoryResponseDTO> atualizar(@PathVariable UUID id, @Valid @RequestBody PatrimonyCategoryRequestDTO dados, Authentication autenticacao) {

        validarAdministrador(autenticacao);

        return ResponseEntity.ok(categoriaService.atualizar(id, dados));
    }

    @PatchMapping("/{id}/desativar")
    public ResponseEntity<PatrimonyCategoryResponseDTO> desativar(@PathVariable UUID id, Authentication autenticacao) {

        validarAdministrador(autenticacao);

        return ResponseEntity.ok(categoriaService.alterarSituacao(id, false));
    }

    @PatchMapping("/{id}/reativar")
    public ResponseEntity<PatrimonyCategoryResponseDTO> reativar(@PathVariable UUID id, Authentication autenticacao) {

        validarAdministrador(autenticacao);

        return ResponseEntity.ok(categoriaService.alterarSituacao(id, true));
    }

    private void validarAdministrador(Authentication autenticacao) {

        boolean administrador = autenticacao != null && autenticacao.getAuthorities().stream()
                .anyMatch(autoridade -> "ROLE_ADMIN".equals(autoridade.getAuthority()) || "ROLE_ADMINISTRADOR".equals(autoridade.getAuthority()));

        if (!administrador) {
            
            throw new AccessDeniedException("Somente administradores podem gerenciar categorias.");
        }
    }
}
