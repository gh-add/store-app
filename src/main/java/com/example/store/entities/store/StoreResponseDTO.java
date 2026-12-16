package com.example.store.entities.store;

import java.util.UUID;

public record StoreResponseDTO(UUID id, String name, String slug) {
    public StoreResponseDTO(Store s){
        this(s.getId(), s.getName(), s.getSlug());
    }
}
