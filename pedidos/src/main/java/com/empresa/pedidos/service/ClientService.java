package com.empresa.pedidos.service;

import com.empresa.pedidos.model.Client;
import com.empresa.pedidos.repository.ClientRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;

    public Client save(Client client){
        return clientRepository.save(client);
    }
    public List<Client> findAll(){
        return clientRepository.findAll().stream().filter(Client::isAtivo).toList();
    }
    public Client findById(Long id){
        return clientRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("cliente não encontrado"));
    }
    public Client update(Long id, Client clientatuAlizado){
        Client client = findById(id);
        client.setName(clientatuAlizado.getName());
        client.setEmail(clientatuAlizado.getEmail());
        client.setTelefone(clientatuAlizado.getTelefone());
        return clientRepository.save(client);
    }
    public void inativar(Long id){
        Client client = findById(id);
        client.setAtivo(false);
        clientRepository.save(client);
    }
}
