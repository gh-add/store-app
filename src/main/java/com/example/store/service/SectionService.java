package com.example.store.service;

import com.example.store.entities.section.*;
import com.example.store.entities.store.Store;
import com.example.store.repositories.SectionRepository;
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
public class SectionService {

    private final SectionRepository repository;
    private final StoreService storeService;

    public List<SectionResponseDTO> getAllSections(UUID storeId) {
        return repository.findByStoreId(storeId).stream()
                .map(SectionResponseDTO::new)
                .toList();
    }

    @Transactional
    public SectionResponseDTO createSection(SectionRequestDTO data) {
        Section newSection = new Section();
        Store store = storeService.findOrThrow(data.store_id());
        newSection.setName(data.name());
        newSection.setSlug(toSlug(data.name()));
        newSection.setStore(store);
        Section saved = repository.save(newSection);
        return new SectionResponseDTO(saved);
    }

    @Transactional
    public SectionResponseDTO updateSection(SectionRequestDTO data, UUID id) {
        Section section = findOrThrow(id);
        section.setName(data.name());
        section.setSlug(toSlug(data.name()));
        return new SectionResponseDTO(section);
    }

    public SectionResponseDTO getSection(UUID sectionId) {
        Section section = findOrThrow(sectionId);
        return new SectionResponseDTO(section);
    }

    public void deleteSection(UUID sectionId) {
        repository.delete(repository.findById(sectionId)
                .orElseThrow(() -> new IllegalArgumentException("Section not found")));
    }

    private String toSlug(String name) {
        String normalized = Normalizer.normalize(name, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");            // remove acentos
        return normalized.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")        // tudo que não é letra/número vira "-"
                .replaceAll("^-+|-+$", "");           // tira hífens das ponta
    }

    public Section findOrThrow(UUID sectionId) {
        return repository.findById(sectionId)
                .orElseThrow(() -> new EntityNotFoundException("Section not found: " + sectionId));
    }

    public Section resolveSection(UUID sectionId, Store store) {
        if (sectionId == null) return null;

        Section section = repository.findById(sectionId)
                .orElseThrow(() -> new EntityNotFoundException("Section not found: " + sectionId));

        if (!section.getStore().getId().equals(store.getId())) {
            throw new IllegalArgumentException("Section do not belongs to this Store");
        }
        return section;
    }

}
