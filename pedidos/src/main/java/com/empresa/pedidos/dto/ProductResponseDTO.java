package com.empresa.pedidos.dto;

public record ProductResponseDTO(
        Long id,
        String name,
        Double price,
        Integer estoque,
        boolean ativo
) {}

