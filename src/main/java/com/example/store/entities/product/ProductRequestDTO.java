package com.example.store.entities.product;
import com.example.store.entities.img_product.ImgProductRequestDTO;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record ProductRequestDTO(
        UUID store_id,
        String name,
        String description,
        BigDecimal price,
        Integer inventory,
        Boolean active,
        UUID section_id,
        List<ImgProductRequestDTO> images
) {
}
