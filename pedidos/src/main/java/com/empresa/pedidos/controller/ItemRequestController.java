package com.empresa.pedidos.controller;

import com.empresa.pedidos.model.ItemRequest;
import com.empresa.pedidos.repository.ItemResquestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/itemrequest")
public class ItemRequestController {
    @Autowired
    private ItemResquestRepository itemresquestRepository;

    @GetMapping
    public List<ItemRequest> listarTodos(){
        return itemresquestRepository.findAll();
    }
    @PostMapping
    public ItemRequest save(@RequestBody ItemRequest itemRequest){
        return itemresquestRepository.save(itemRequest);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ItemRequest> buscarID(@PathVariable Long id){
        return itemresquestRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        itemresquestRepository.deleteById(id);
    }



}
