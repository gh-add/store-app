package com.example.store.repositories;
import com.example.store.entities.img_product.ImgProduct;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ImgProductRepository extends JpaRepository<ImgProduct, UUID> {
}
