package com.empresa.pedidos.dto;

import java.util.List;

public record OrdersRequestDTO(
        Long clienteId,
        List<Long> produtosIds
) {}

