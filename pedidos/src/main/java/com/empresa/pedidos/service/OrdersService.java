package com.empresa.pedidos.service;

import com.empresa.pedidos.dto.OrdersRequestDTO;
import com.empresa.pedidos.model.Client;
import com.empresa.pedidos.model.Product;
import com.empresa.pedidos.model.Orders;
import com.empresa.pedidos.model.StatusOrders;
import com.empresa.pedidos.repository.OrdersRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdersService {
    @Autowired
    private OrdersRepository ordersRepository;
    @Autowired
    private ClientService clientService;
    @Autowired
    private ProductService productService;

    public Orders criarOrder(OrdersRequestDTO dto) {
        Client cliente = clientService.findById(dto.clienteId());
        if (!cliente.isAtivo()) {
            throw new RuntimeException("Cliente inativo não pode fazer order");
        }

        List<Product> produtos = dto.produtosIds().stream()
                .map(productService::findById)
                .toList();

        for (Product p : produtos) {
            if (p.getEstoque() <= 0) {
                throw new RuntimeException("Produto sem estoque: " + p.getName());
            }
        }

        double valorTotal = produtos.stream().mapToDouble(Product::getPrice).sum();

        Orders order = new Orders();
        order.setCliente(cliente);
        order.setProdutos(produtos);
        order.setValorTotal(valorTotal);
        order.setStatus(StatusOrders.OPEN);

        return ordersRepository.save(order);
    }

    public Orders atualizarStatus(Long id, StatusOrders novoStatus) {
        Orders order = ordersRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order não encontrado"));

        if (order.getStatus() == StatusOrders.CANCELED || order.getStatus() == StatusOrders.DELIVERED) {
            throw new RuntimeException("Não é possível alterar status de order CANCELADO ou ENTREGUE");
        }

        order.setStatus(novoStatus);
        return ordersRepository.save(order);
    }

    public List<Orders> listarTodos() {
        return ordersRepository.findAll();
    }

    public Orders buscarPorId(Long id) {
        return ordersRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order não encontrado"));
    }
}

