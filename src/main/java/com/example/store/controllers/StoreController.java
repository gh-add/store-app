package com.example.store.controllers;

import com.example.store.entities.store.*;
import com.example.store.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/store")
public class StoreController {

    private final StoreService service;

    @GetMapping
    public List<StoreResponseDTO> getAllStores(){
        return service.getAllStores();
    }

    @PostMapping
    public ResponseEntity<StoreResponseDTO> createStore(@RequestBody StoreRequestDTO data){
        return ResponseEntity.ok(service.createStore(data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StoreResponseDTO> updateStore(@PathVariable UUID id, @RequestBody StoreRequestDTO data){
        return ResponseEntity.ok(service.updateStore(data, id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StoreResponseDTO> getStore(@PathVariable UUID id){
        return ResponseEntity.ok(service.getStore(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStore(@PathVariable UUID id){
        service.deleteStore(id);
        return ResponseEntity.noContent().build();
    }

}
