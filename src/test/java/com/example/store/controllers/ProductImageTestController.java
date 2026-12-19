package com.example.store.controllers;

import com.example.store.entities.img_product.ImgProductRequestDTO;
import com.example.store.entities.product.Product;

import com.example.store.service.ImgProductService;
import com.example.store.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Profile("dev")
@RestController
@RequestMapping("/product/tester")
@RequiredArgsConstructor
public class ProductImageTestController {

    private final ProductService productService;
    private final ImgProductService imgProductService;

    @PutMapping(
            value = "/{id}/images",
            consumes = "multipart/form-data"
    )
    public ResponseEntity<Void> syncImages(
            @PathVariable UUID id,
            @ModelAttribute ImgProductRequestDTO data
    ) {

        Product product = productService.findOrThrow(id);
        imgProductService.syncImages(product, List.of(data));

        return ResponseEntity.noContent().build();
    }
}