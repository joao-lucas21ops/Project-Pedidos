package com.empresa.pedidos.service;

import com.empresa.pedidos.model.Product;
import com.empresa.pedidos.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product save(Product product) {
        if (product.getPrice() <= 0) {
            throw new RuntimeException("Preço deve ser maior que zero");
        }
        if (product.getEstoque() < 0) {
            throw new RuntimeException("Estoque não pode ser negativo");
        }
        return productRepository.save(product);
    }

    public List<Product> findAll() {
        return productRepository.findAll().stream()
                .filter(p -> p.getEstoque() > 0 && p.isAtivo())
                .collect(Collectors.toList());
    }

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));
    }

    public Product update(Long id, Product atualizado) {
        Product product = findById(id);
        product.setName(atualizado.getName());
        product.setPrice(atualizado.getPrice());
        product.setEstoque(atualizado.getEstoque());
        return productRepository.save(product);
    }

    public void inativar(Long id) {
        Product product = findById(id);
        product.setAtivo(false);
        productRepository.save(product);
    }

    public List<Product> estoqueBaixo() {
        return productRepository.findAll().stream()
                .filter(p -> p.getEstoque() < 5 && p.isAtivo())
                .collect(Collectors.toList());
    }
}
