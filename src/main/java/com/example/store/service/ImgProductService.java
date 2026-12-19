package com.example.store.service;

import com.example.store.entities.img_product.*;
import com.example.store.entities.product.Product;
import com.example.store.repositories.ImgProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetUrlRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.core.sync.RequestBody;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ImgProductService {

    @Value("${aws.bucket.name}")
    private String bucketName;

    private final S3Client s3Client;
    private final ImgProductRepository repository;

    @Transactional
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
            throw new IllegalArgumentException("There must be exactly one primary image");
        }

        List<UUID> idsSent = requestedImages.stream()
                .map(ImgProductRequestDTO::id)
                .filter(Objects::nonNull)
                .toList();
        if (idsSent.size() != new HashSet<>(idsSent).size()) {
            throw new IllegalArgumentException("Duplicate image IDs are not allowed");
        }
    }

    private String uploadIMG(MultipartFile multipartFile) {
        String fileName = UUID.randomUUID() + "-" + multipartFile.getOriginalFilename();
        try {
            PutObjectRequest putOb = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(fileName)
                    .contentType(multipartFile.getContentType())
                    .build();
            s3Client.putObject(putOb, RequestBody.fromBytes(multipartFile.getBytes()));
            GetUrlRequest request = GetUrlRequest.builder()
                    .bucket(bucketName)
                    .key(fileName)
                    .build();
            return s3Client.utilities().getUrl(request).toString();
        } catch (Exception e){
            log.error("Error to upload image: {} ", e.getMessage());
            return "";
        }
    }
}