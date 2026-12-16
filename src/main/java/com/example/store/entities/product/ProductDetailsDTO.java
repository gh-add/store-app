package com.example.store.entities.product;
import com.example.store.entities.img_product.ImgProduct;
import com.example.store.entities.section.Section;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record ProductDetailsDTO(
        UUID id,
        String name,
        String description,
        BigDecimal price,
        Integer inventory,
        Boolean active,
        UUID storeId,
        SectionDTO section,
        List<ImgProductDTO> images
) {
    public ProductDetailsDTO(Product p) {
        this(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getInventory(),
                p.getActive(),
                p.getStore().getId(),
                p.getSection() == null ? null : new SectionDTO(p.getSection()),
                p.getImages().stream().map(ImgProductDTO::new).toList()
        );
    }

    public record SectionDTO(UUID id, String name, String slug) {
        public SectionDTO(Section s) {
            this(s.getId(), s.getName(), s.getSlug());
        }
    }

    public record ImgProductDTO(UUID id, String url, Integer position, Boolean principal) {
        public ImgProductDTO(ImgProduct i) {
            this(i.getId(), i.getUrl(), i.getPosition(), i.getPrincipal());
        }
    }
}
