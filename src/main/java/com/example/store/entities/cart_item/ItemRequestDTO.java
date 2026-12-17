package com.example.store.entities.cart_item;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ItemRequestDTO(
        UUID product_id,
        @NotNull(message = "quantity is mandatory")
        @Min(value = 1, message = "quantity must be > 0")
        int quantity) {
}
