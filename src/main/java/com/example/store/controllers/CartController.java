package com.example.store.controllers;

import com.example.store.entities.cart_item.*;
import com.example.store.entities.cart.CartResponseDTO;
import com.example.store.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {

    private static final String SESSION_HEADER_TOKEN = "X-Cart-Session";
    private final CartService service;

    @GetMapping
    public ResponseEntity<CartResponseDTO> getCart(
            @RequestHeader(value = SESSION_HEADER_TOKEN, required = false) String sessionID){
        return ResponseEntity.ok(service.getCart(sessionID));
    }

    @PostMapping("/item/{storeId}")
    public ResponseEntity<CartResponseDTO> addItemToCart(
            @PathVariable UUID storeId,
            @RequestHeader(value = SESSION_HEADER_TOKEN, required = false) String sessionID,
            @Valid @RequestBody ItemRequestDTO data) {
        return ResponseEntity.ok(service.addItem(storeId, sessionID, data));
    }

    @PatchMapping("/item/{id}")
    public ResponseEntity<CartResponseDTO> updateQuantity(
            @PathVariable UUID id,
            @RequestHeader(value = SESSION_HEADER_TOKEN, required = false) String sessionID,
            @Valid @RequestBody ItemRequestDTO data){
        return ResponseEntity.ok(service.updateQuantity(id, sessionID, data.quantity()));
    }

    @DeleteMapping("/item/{id}")
    public ResponseEntity<Void> removeItemFromCart(
            @PathVariable UUID id,
            @RequestHeader(value = SESSION_HEADER_TOKEN, required = false) String sessionID) {
        service.removeItem(id, sessionID);
        return ResponseEntity.noContent().build();
    }

}
