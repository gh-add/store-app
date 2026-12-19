package com.example.store.controllers;
import com.example.store.entities.product.*;
import com.example.store.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {

    private final ProductService service;

    @GetMapping("all/{storeId}")
    public List<ProductDetailsDTO> getAllProducts(@PathVariable UUID storeId){
        return service.getAllProducts(storeId);
    }

    @GetMapping("all/active/{storeId}")
    public List<ProductDetailsDTO> getProducts(@PathVariable UUID storeId){
        return service.getProducts(storeId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDetailsDTO> getProduct(@PathVariable UUID id){
        return ResponseEntity.ok(service.getProductDetail(id));
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<ProductDetailsDTO> createProduct(@RequestBody @Valid ProductRequestDTO data) {
        return ResponseEntity.ok(service.createProduct(data));
    }

    @PutMapping(
            value = "/{id}",
            consumes = "multipart/form-data"
    )
    public ResponseEntity<ProductDetailsDTO> updateProduct(@PathVariable UUID id, @RequestBody @Valid ProductRequestDTO data){
        return ResponseEntity.ok(service.updateProduct(data, id));
    }

    @PatchMapping("/status/{id}")
    public ResponseEntity<Void> statusProduct(@PathVariable UUID id){
        service.toggleStatus(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID id){
        service.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

}
