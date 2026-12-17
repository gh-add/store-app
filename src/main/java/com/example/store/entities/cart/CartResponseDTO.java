package com.example.store.entities.cart;

import com.example.store.entities.cart_item.CartItem;
import com.example.store.entities.product.ProductDetailsDTO;

import java.util.List;
import java.util.UUID;

public record CartResponseDTO(
        UUID id,
        UUID store_id,
        String session_id,
        List<CartItemDTO> items
        ) {
    public CartResponseDTO(Cart c){
        this(
                c.getId(),
                c.getStore().getId(),
                c.getSessionID(),
                c.getItems().stream().map(CartResponseDTO.CartItemDTO::new).toList()
        );
    }

    public record CartItemDTO(UUID id, int quantity, ProductDetailsDTO product){
        public CartItemDTO(CartItem item){
            this(
                    item.getId(),
                    item.getQuantity(),
                    new ProductDetailsDTO(item.getProduct())
            );
        }
    }
}
