package com.empresa.pedidos.controller;


import com.empresa.pedidos.dto.ProductRequestDTO;
import com.empresa.pedidos.dto.ProductResponseDTO;
import com.empresa.pedidos.model.Product;
import com.empresa.pedidos.service.ProductService;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDTO> save(@Valid @RequestBody ProductRequestDTO dto) {
        Product product = new Product();
        product.setName(dto.name());
        product.setPrice(dto.price());
        product.setEstoque(dto.estoque());

        Product saved = productService.save(product);

        ProductResponseDTO response = new ProductResponseDTO(
                saved.getId(), saved.getName(), saved.getPrice(), saved.getEstoque(), saved.isAtivo()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> findAll() {
        List<ProductResponseDTO> response = productService.findAll().stream()
                .map(p -> new ProductResponseDTO(p.getId(), p.getName(), p.getPrice(), p.getEstoque(), p.isAtivo()))
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> findById(@PathVariable Long id) {
        Product p = productService.findById(id);
        ProductResponseDTO response = new ProductResponseDTO(p.getId(), p.getName(), p.getPrice(), p.getEstoque(), p.isAtivo());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO dto) {
        Product atualizado = new Product();
        atualizado.setName(dto.name());
        atualizado.setPrice(dto.price());
        atualizado.setEstoque(dto.estoque());

        Product updated = productService.update(id, atualizado);

        ProductResponseDTO response = new ProductResponseDTO(updated.getId(), updated.getName(), updated.getPrice(), updated.getEstoque(), updated.isAtivo());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> inativar(@PathVariable Long id) {
        productService.inativar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/estoque-baixo")
    public ResponseEntity<List<ProductResponseDTO>> estoqueBaixo() {
        List<ProductResponseDTO> response = productService.estoqueBaixo().stream()
                .map(p -> new ProductResponseDTO(p.getId(), p.getName(), p.getPrice(), p.getEstoque(), p.isAtivo()))
                .toList();
        return ResponseEntity.ok(response);
    }
}

