package com.example.store.service;

import com.example.store.entities.store.*;
import com.example.store.repositories.StoreRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StoreService {

    private final StoreRepository repository;

    public List<StoreResponseDTO> getAllStores() {
        return repository.findAll().stream()
                .map(StoreResponseDTO::new)
                .toList();
    }

    @Transactional
    public StoreResponseDTO createStore(StoreRequestDTO data) {
        Store newStore = new Store();
        newStore.setName(data.name());
        newStore.setSlug(toSlug(data.name()));
        Store saved = repository.save(newStore);
        return new StoreResponseDTO(saved);
    }

    @Transactional
    public StoreResponseDTO updateStore(StoreRequestDTO data, UUID id) {
        Store store = findOrThrow(id);
        store.setName(data.name());
        store.setSlug(toSlug(data.name()));
        return new StoreResponseDTO(store);
    }

    public StoreResponseDTO getStore(UUID id) {
        Store store = findOrThrow(id);
        return new StoreResponseDTO(store);
    }

    public void deleteStore(UUID storeId) {
        repository.delete(repository.findById(storeId)
                .orElseThrow(() -> new IllegalArgumentException("Store not found")));
    }

    private String toSlug(String name) {
        String normalized = Normalizer.normalize(name, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");            // remove acentos
        return normalized.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")        // tudo que não é letra/número vira "-"
                .replaceAll("^-+|-+$", "");           // tira hífens das ponta
    }

    public Store findOrThrow(UUID storeId) {
        return repository.findById(storeId)
                .orElseThrow(() -> new EntityNotFoundException("Store not found: " + storeId));
    }
}
