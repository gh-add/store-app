package com.example.store.entities.product;
import com.example.store.entities.img_product.ImgProduct;
import com.example.store.entities.section.Section;
import com.example.store.entities.store.Store;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name ="product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue
    private UUID id;

    private String name;
    private String description;
    private BigDecimal price;
    private Integer inventory;
    private Boolean active;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="section_id")
    private Section section;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="store_id", nullable=false)
    private Store store;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position")
    private List<ImgProduct> images = new ArrayList<>();

    public void status(){
        this.active = !this.active;
    }

    public void addImage(ImgProduct img) {
        images.add(img);
        img.setProduct(this);
    }
}

