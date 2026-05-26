package com.empresa.pedidos.controller;

import com.empresa.pedidos.dto.ClientRequestDTO;
import com.empresa.pedidos.dto.ClientResponseDTO;
import com.empresa.pedidos.model.Client;
import com.empresa.pedidos.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientResponseDTO> save(@Valid @RequestBody ClientRequestDTO dto) {
        Client client = new Client();
        client.setName(dto.name());
        client.setCpf(dto.cpf());
        client.setEmail(dto.email());
        client.setTelefone(dto.telefone());

        Client saved = clientService.save(client);

        ClientResponseDTO response = new ClientResponseDTO(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getTelefone(),
                saved.isAtivo()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ClientResponseDTO>> findAll() {
        List<ClientResponseDTO> response = clientService.findAll().stream()
                .map(c -> new ClientResponseDTO(c.getId(), c.getName(), c.getEmail(), c.getTelefone(), c.isAtivo()))
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientResponseDTO> findById(@PathVariable Long id) {
        Client c = clientService.findById(id);
        ClientResponseDTO response = new ClientResponseDTO(
                c.getId(),
                c.getName(),
                c.getEmail(),
                c.getTelefone(),
                c.isAtivo()
        );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClientResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ClientRequestDTO dto) {
        Client clientAtualizado = new Client();
        clientAtualizado.setName(dto.name());
        clientAtualizado.setCpf(dto.cpf());
        clientAtualizado.setEmail(dto.email());
        clientAtualizado.setTelefone(dto.telefone());

        Client updated = clientService.update(id, clientAtualizado);

        ClientResponseDTO response = new ClientResponseDTO(
                updated.getId(),
                updated.getName(),
                updated.getEmail(),
                updated.getTelefone(),
                updated.isAtivo()
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> inativar(@PathVariable Long id) {
        clientService.inativar(id);
        return ResponseEntity.noContent().build();
    }
}

