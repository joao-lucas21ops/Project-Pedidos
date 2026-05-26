package com.empresa.pedidos.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "TB_REQUEST")

public class Request {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
    @OneToMany(mappedBy = "request", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ItemRequest> items;
}
