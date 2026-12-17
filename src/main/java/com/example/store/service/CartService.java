package com.example.store.service;

import com.example.store.entities.cart.*;
import com.example.store.entities.cart_item.CartItem;
import com.example.store.entities.cart_item.ItemRequestDTO;
import com.example.store.entities.product.Product;
import com.example.store.entities.store.Store;
import com.example.store.repositories.CartRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.flywaydb.core.internal.util.StringUtils;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository repository;
    private final StoreService storeService;
    private final ProductService productService;

    public CartResponseDTO getCart(String sessionID) {
        return new CartResponseDTO(findCart(sessionID));
    }

    @Transactional
    public void removeItem(UUID id, String sessionID) {
        Cart cart = findCart(sessionID);
        cart.removeItem(findItem(cart, id));
    }

    @Transactional
    public CartResponseDTO updateQuantity(UUID id, String sessionID, int quantity) {
        Cart cart = findCart(sessionID);
        CartItem item = findItem(cart, id);
        if (quantity > item.getProduct().getInventory()) {
            throw new IllegalArgumentException("Quantity exceeds stock");
        }
        item.setQuantity(quantity);
        return new CartResponseDTO(cart);

    }

    @Transactional
    public CartResponseDTO addItem(UUID storeId, String sessionID, ItemRequestDTO data) {
        Cart cart = getOrCreateCart(sessionID, storeId);
        Product product = productService.findOrThrow(data.product_id());
        if(!product.getStore().getId().equals(storeId) || !product.getActive()){
            throw new EntityNotFoundException("Request not Validated, Product: " + data.product_id());
        }
        CartItem item = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(product.getId()))
                .findFirst()
                .orElse(null);
        int newQuantity = (item == null ? 0 : item.getQuantity()) + data.quantity();
        if (newQuantity > product.getInventory()) {
            throw new IllegalArgumentException("Quantity exceeds stock");
        }
        if(item == null){
            cart.addItem(new CartItem(cart, product, data.quantity()));
        }else{
            item.setQuantity(newQuantity);
        }
        Cart saved = repository.save(cart);
        return new CartResponseDTO(saved);
    }

    private Optional<Cart> findCartOptional(String sessionID) {
        if (!StringUtils.hasText(sessionID)) return Optional.empty();
        return repository.findBySessionID(sessionID.trim());
    }

    private Cart findCart(String sessionID){
        return findCartOptional(sessionID)
                .orElseThrow(() -> new EntityNotFoundException("Cart not found"));
    }

    private Cart getOrCreateCart(String sessionID, UUID storeId){
        return findCartOptional(sessionID).orElseGet(() -> {
            Store store = storeService.findOrThrow(storeId);
            Cart newCart = new Cart();
            newCart.setStore(store);
            newCart.setSessionID(UUID.randomUUID().toString());
            return repository.save(newCart);
        });
    }

    private CartItem findItem(Cart cart, UUID itemId) {
        return cart.getItems().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Item not found: " + itemId));
    }
}
