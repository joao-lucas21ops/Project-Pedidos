package com.empresa.pedidos.dto;

import com.empresa.pedidos.model.StatusOrders;
import java.time.LocalDateTime;
import java.util.List;

public record OrdersResponseDTO(
        Long id,
        String clienteNome,
        List<String> produtos,
        Double valorTotal,
        StatusOrders status,
        LocalDateTime dataCriacao
) {}
