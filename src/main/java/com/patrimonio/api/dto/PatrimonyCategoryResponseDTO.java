package com.patrimonio.api.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.patrimonio.api.model.PatrimonyCategory;

public record PatrimonyCategoryResponseDTO(
    UUID id,
    String codigo,
    String nome,
    String descricao,
    Integer periodicidadeMeses,
    Boolean ativo,
    LocalDateTime criadoEm,
    LocalDateTime atualizadoEm) {

    public static PatrimonyCategoryResponseDTO fromEntity(
            PatrimonyCategory categoria) {

        return new PatrimonyCategoryResponseDTO(
            categoria.getId(),
            categoria.getCodigo(),
            categoria.getNome(),
            categoria.getDescricao(),
            categoria.getPeriodicidadeMeses(),
            categoria.getAtivo(),
            categoria.getCriadoEm(),
            categoria.getAtualizadoEm()
        );
    }
}