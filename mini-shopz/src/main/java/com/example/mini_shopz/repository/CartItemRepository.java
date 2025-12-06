package com.example.mini_shopz.repository;

import com.example.mini_shopz.entity.Cart;
import com.example.mini_shopz.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem,Long> {

    List<CartItem> findByCart(Cart cart);
}
