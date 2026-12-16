package com.example.store.repositories;
import com.example.store.entities.section.Section;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SectionRepository extends JpaRepository<Section, UUID> {
    List<Section> findByStoreId(UUID storeId);
}
