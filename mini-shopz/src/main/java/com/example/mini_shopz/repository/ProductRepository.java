package com.example.mini_shopz.repository;

import com.example.mini_shopz.entity.Category;
import com.example.mini_shopz.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository  extends JpaRepository<Product,Long> {
    List<Product> findByCategory(Category category);
}
