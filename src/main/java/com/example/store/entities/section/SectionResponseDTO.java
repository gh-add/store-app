package com.example.store.entities.section;

import java.util.UUID;

public record SectionResponseDTO(UUID id, String name, String slug, UUID store_id) {
    public SectionResponseDTO(Section s){
        this(s.getId(), s.getName(), s.getSlug(), s.getStore().getId());
    }
}
