package com.example.mini_shopz.repository;

import com.example.mini_shopz.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
}
