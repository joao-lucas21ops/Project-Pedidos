package com.empresa.pedidos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "TB_ITEMREQUEST")

public class ItemRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
}
