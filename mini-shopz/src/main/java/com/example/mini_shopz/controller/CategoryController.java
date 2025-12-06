package com.example.mini_shopz.controller;


import com.example.mini_shopz.entity.Category;
import com.example.mini_shopz.entity.Product;
import com.example.mini_shopz.service.CategoryService;
import com.example.mini_shopz.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
@AllArgsConstructor
public class CategoryController {

    private  CategoryService categoryService;
    private  ProductService productService;

    @GetMapping("/category/{id}")
    public String viewCategory(@PathVariable Long id, Model model) {
        Category category = categoryService.findAll()
                .stream().filter(c -> c.getCategoryId().equals(id))
                .findFirst().orElse(null);

        if (category != null) {
            List<Product> products = productService.findByCategory(category);
            model.addAttribute("category", category);
            model.addAttribute("products", products);
            return "category-products";
        }

        return "redirect:/home";
    }
}

