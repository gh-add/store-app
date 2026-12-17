package com.example.store.entities.img_product;

import com.example.store.entities.product.Product;
import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name ="img_product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ImgProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String url;
    private Integer position;
    private Boolean principal;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="product_id", nullable = false)
    private Product product;
}
