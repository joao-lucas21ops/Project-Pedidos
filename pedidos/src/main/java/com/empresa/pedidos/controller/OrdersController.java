package com.empresa.pedidos.controller;

import com.empresa.pedidos.dto.OrdersRequestDTO;
import com.empresa.pedidos.dto.OrdersResponseDTO;
import com.empresa.pedidos.model.Orders;
import com.empresa.pedidos.model.Product;
import com.empresa.pedidos.model.StatusOrders;
import com.empresa.pedidos.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrdersController {
    @Autowired
    private OrdersService ordersService;

    @PostMapping
    public ResponseEntity<OrdersResponseDTO> criar(@RequestBody OrdersRequestDTO dto) {
        Orders order = ordersService.criarOrder(dto);
        OrdersResponseDTO response = new OrdersResponseDTO(
                order.getId(),
                order.getCliente().getName(),
                order.getProdutos().stream().map(Product::getName).toList(),
                order.getValorTotal(),
                order.getStatus(),
                order.getDataCriacao()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<OrdersResponseDTO>> listarTodos() {
        List<OrdersResponseDTO> response = ordersService.listarTodos().stream()
                .map(o -> new OrdersResponseDTO(
                        o.getId(),
                        o.getCliente().getName(),
                        o.getProdutos().stream().map(Product::getName).toList(),
                        o.getValorTotal(),
                        o.getStatus(),
                        o.getDataCriacao()
                ))
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdersResponseDTO> buscarPorId(@PathVariable Long id) {
        Orders o = ordersService.buscarPorId(id);
        OrdersResponseDTO response = new OrdersResponseDTO(
                o.getId(),
                o.getCliente().getName(),
                o.getProdutos().stream().map(Product::getName).toList(),
                o.getValorTotal(),
                o.getStatus(),
                o.getDataCriacao()
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<OrdersResponseDTO> atualizarStatus(@PathVariable Long id, @RequestParam StatusOrders status) {
        Orders o = ordersService.atualizarStatus(id, status);
        OrdersResponseDTO response = new OrdersResponseDTO(
                o.getId(),
                o.getCliente().getName(),
                o.getProdutos().stream().map(Product::getName).toList(),
                o.getValorTotal(),
                o.getStatus(),
                o.getDataCriacao()
        );
        return ResponseEntity.ok(response);
    }
}

