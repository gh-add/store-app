package com.example.store.entities.img_product;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public record ImgProductRequestDTO(
        UUID id,
        Boolean principal,
        MultipartFile image) {
}
