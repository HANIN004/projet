package com.example.mini_shopz.repository;

import com.example.mini_shopz.entity.Cart;
import com.example.mini_shopz.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart,Long> {
    Optional<Cart>findByUser(User user);

}
