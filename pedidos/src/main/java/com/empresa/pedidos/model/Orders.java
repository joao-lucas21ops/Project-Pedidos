package com.empresa.pedidos.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "TB_ORDERS")
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Client cliente;

    @ManyToMany
    private List<Product> produtos;

    private Double valorTotal;

    @Enumerated(EnumType.STRING)
    private StatusOrders status = StatusOrders.OPEN;

    private LocalDateTime dataCriacao = LocalDateTime.now();
}




