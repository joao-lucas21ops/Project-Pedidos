package com.empresa.pedidos.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ProductRequestDTO(
        @NotBlank(message = "Nome é obrigatório")
        String name,

        @Positive(message = "Preço deve ser maior que zero")
        Double price,

        @Min(value = 0, message = "Estoque não pode ser negativo")
        Integer estoque
) {}

