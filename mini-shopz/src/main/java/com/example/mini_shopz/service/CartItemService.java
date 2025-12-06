package com.example.mini_shopz.service;

import com.example.mini_shopz.entity.Cart;
import com.example.mini_shopz.entity.CartItem;
import com.example.mini_shopz.repository.CartItemRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CartItemService {

    private final CartItemRepository cartItemRepository;

    public List<CartItem> findByCart(Cart cart) {
        return cartItemRepository.findByCart(cart);
    }

    public CartItem save(CartItem item) {
        return cartItemRepository.save(item);
    }

    public void delete(Long id) {
        cartItemRepository.deleteById(id);
    }

    public CartItem findById(Long id) {
        return cartItemRepository.findById(id).orElse(null);
    }
}

