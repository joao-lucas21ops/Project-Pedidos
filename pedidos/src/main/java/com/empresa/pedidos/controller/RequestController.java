package com.empresa.pedidos.controller;

import com.empresa.pedidos.model.Request;
import com.empresa.pedidos.repository.RequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/requests")
public class RequestController {
    @Autowired
    private RequestRepository requestRepository;

    @GetMapping
    public List<Request> listarTodos(){
        return requestRepository.findAll();
    }
    @PostMapping
    public Request save(@RequestBody Request request){
        return requestRepository.save(request);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Request> buscarID(@PathVariable Long id){
        return requestRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        requestRepository.deleteById(id);
    }
}
