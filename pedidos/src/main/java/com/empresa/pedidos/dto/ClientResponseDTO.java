package com.empresa.pedidos.dto;

public record ClientResponseDTO(
        Long id,
        String name,
        String email,
        String telefone,
        boolean ativo
){}
