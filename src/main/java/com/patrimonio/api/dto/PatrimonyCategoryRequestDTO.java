package com.patrimonio.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PatrimonyCategoryRequestDTO(

    @NotBlank(message = "O código da categoria é obrigatório.")
    @Size(max = 50)
    String codigo,

    @NotBlank(message = "O nome da categoria é obrigatório.")
    @Size(max = 150)
    String nome,

    @Size(max = 500)
    String descricao,

    @Min(value = 1, message = "A periodicidade deve ser de pelo menos 1 mês.")
    Integer periodicidadeMeses

) {}
