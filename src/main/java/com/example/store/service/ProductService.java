package com.example.store.service;
import com.example.store.entities.product.*;
import com.example.store.entities.section.Section;
import com.example.store.entities.store.Store;
import com.example.store.repositories.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final StoreService storeService;
    private final SectionService sectionService;
    private final ImgProductService imgService;
    private final ProductRepository repository;

    public List<ProductDetailsDTO> getAllProducts(UUID storeId) {
        return repository.findAllByStoreId(storeId).stream()
                .map(ProductDetailsDTO::new)
                .toList();
    }


    public List<ProductDetailsDTO> getProducts(UUID storeId) {
        return repository.findAllActiveByStoreId(storeId).stream()
                .map(ProductDetailsDTO::new)
                .toList();
    }

    @Transactional
    public ProductDetailsDTO createProduct(ProductRequestDTO data) {
        Store store = storeService.findOrThrow(data.store_id());
        Section section = sectionService.resolveSection(data.section_id(), store);

        Product product = new Product();
        product.setStore(store);
        product.setSection(section);
        product.setName(data.name());
        product.setDescription(data.description());
        product.setPrice(data.price());
        product.setInventory(data.inventory());
        product.setActive(data.active() == null || data.active());

        imgService.syncImages(product, data.images());
        Product saved = repository.save(product);

        return new ProductDetailsDTO(saved);
    }

    @Transactional
    public ProductDetailsDTO updateProduct(ProductRequestDTO data, UUID productId) {
        Product product = findOrThrow(productId);
        Section section = sectionService.resolveSection(data.section_id(), product.getStore());

        product.setSection(section);
        product.setName(data.name());
        product.setDescription(data.description());
        product.setPrice(data.price());
        product.setInventory(data.inventory());

        imgService.syncImages(product, data.images());
        Product saved = repository.save(product);
        return new ProductDetailsDTO(saved);
    }


    public ProductDetailsDTO getProductDetail(UUID productId){
        Product product = repository.findDetailsById(productId)
                .orElseThrow(()-> new EntityNotFoundException("Product not found: " + productId));
        return new ProductDetailsDTO(product);
    }

    public void deleteProduct(UUID productId){
        repository.delete(repository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found")));
    }

    @Transactional
    public void toggleStatus(UUID productId){
        findOrThrow(productId).status();
    }

    public Product findOrThrow(UUID id){
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found: " + id));
    }



}
