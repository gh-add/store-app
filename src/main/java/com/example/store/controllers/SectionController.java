package com.example.store.controllers;

import com.example.store.entities.section.SectionRequestDTO;
import com.example.store.entities.section.SectionResponseDTO;
import com.example.store.service.SectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/section")
public class SectionController {

    private final SectionService sectionService;

    @GetMapping("/all/{storeId}")
    public List<SectionResponseDTO> getSections(@PathVariable UUID storeId){
        return sectionService.getAllSections(storeId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SectionResponseDTO> getSection(@PathVariable UUID id){
        return ResponseEntity.ok(sectionService.getSection(id));
    }

    @PostMapping
    public ResponseEntity<SectionResponseDTO> createSection(@RequestBody SectionRequestDTO data){
        return ResponseEntity.ok(sectionService.createSection(data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SectionResponseDTO> updateSection(@RequestBody SectionRequestDTO data, @PathVariable UUID id){
        return ResponseEntity.ok(sectionService.updateSection(data, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SectionResponseDTO> deleteSection(@PathVariable UUID id){
        sectionService.deleteSection(id);
        return ResponseEntity.noContent().build();
    }
}
