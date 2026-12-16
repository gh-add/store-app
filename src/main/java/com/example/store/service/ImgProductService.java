package com.example.store.service;

import com.example.store.entities.img_product.*;
import com.example.store.entities.product.Product;
import com.example.store.repositories.ImgProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ImgProductService {
    private final ImgProductRepository repository;

    public void syncImages(Product product, List<ImgProductRequestDTO> requestedImages) {
        if (requestedImages == null) return;
        validate(requestedImages);

        Map<UUID, ImgProduct> savedImagesById = product.getImages().stream()
                .collect(Collectors.toMap(ImgProduct::getId, Function.identity()));

        removeImagesNotSent(product, requestedImages, savedImagesById);
        demoteOldPrincipals(requestedImages, savedImagesById);
        repository.flush();
        saveOrUpdateImages(product, requestedImages, savedImagesById);
    }

    private void removeImagesNotSent(Product product, List<ImgProductRequestDTO> requestedImages, Map<UUID, ImgProduct> savedImagesById) {
        Set<UUID> idsSent = requestedImages.stream()
                .map(ImgProductRequestDTO::id)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        for (UUID id : idsSent) {
            if (!savedImagesById.containsKey(id)) {
                throw new IllegalArgumentException("Image do not belong to Product: " + id);
            }
        }
        product.getImages().removeIf(image -> !idsSent.contains(image.getId()));   // orphanRemoval apaga
    }


    private void demoteOldPrincipals(List<ImgProductRequestDTO> requestedImages, Map<UUID, ImgProduct> savedImagesById) {
        for (ImgProductRequestDTO requested : requestedImages) {
            boolean isSavedImage = requested.id() != null;
            boolean isPrincipal = Boolean.TRUE.equals(requested.principal());
            if (isSavedImage && !isPrincipal) {
                savedImagesById.get(requested.id()).setPrincipal(false);
            }
        }
    }

    private void saveOrUpdateImages(Product product, List<ImgProductRequestDTO> requestedImages, Map<UUID, ImgProduct> savedImagesById) {
        for (int position = 0; position < requestedImages.size(); position++) {
            ImgProductRequestDTO requested = requestedImages.get(position);
            boolean isPrincipal = Boolean.TRUE.equals(requested.principal());

            if (requested.id() != null) {
                ImgProduct image = savedImagesById.get(requested.id());
                image.setPosition(position);
                image.setPrincipal(isPrincipal);
                if (requested.image() != null) {
                    image.setUrl(uploadIMG(requested.image()));
                }
            } else {
                ImgProduct image = new ImgProduct();
                image.setUrl(requested.image() != null ? uploadIMG(requested.image()) : "");
                image.setPosition(position);
                image.setPrincipal(isPrincipal);
                product.addImage(image);
            }
        }
    }

    private void validate(List<ImgProductRequestDTO> requestedImages) {
        long principalCount = requestedImages.stream()
                .filter(image -> Boolean.TRUE.equals(image.principal()))
                .count();
        if (principalCount != 1) {
            throw new IllegalArgumentException("Deve haver exatamente uma imagem principal");
        }

        List<UUID> idsSent = requestedImages.stream()
                .map(ImgProductRequestDTO::id)
                .filter(Objects::nonNull)
                .toList();
        if (idsSent.size() != new HashSet<>(idsSent).size()) {
            throw new IllegalArgumentException("Há ids de imagem repetidos");
        }
    }

    private String uploadIMG(MultipartFile file) {
        return "Photo";   // to be built
    }
}