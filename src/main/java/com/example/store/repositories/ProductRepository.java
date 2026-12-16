package com.example.store.repositories;
import com.example.store.entities.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

  @Query(""" 
    SELECT p FROM Product p
    LEFT JOIN FETCH p.section
    LEFT JOIN FETCH p.images
    WHERE p.store.id = :storeId
      AND p.active = true
    """)
  List<Product> findAllActiveByStoreId(@Param("storeId") UUID storeId);

  @Query("""
    SELECT p FROM Product p
    LEFT JOIN FETCH p.section
    LEFT JOIN FETCH p.images
    WHERE p.store.id = :storeId
    """)
  List<Product> findAllByStoreId(@Param("storeId") UUID storeId);

  @Query("""
    SELECT p FROM Product p
    LEFT JOIN FETCH p.section
    LEFT JOIN FETCH p.images
    WHERE p.id = :id
    """)
  Optional<Product> findDetailsById(@Param("id") UUID id);
}
