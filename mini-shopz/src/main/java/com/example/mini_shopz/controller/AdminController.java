package com.example.mini_shopz.controller;

import com.example.mini_shopz.entity.Product;
import com.example.mini_shopz.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@AllArgsConstructor

public class AdminController {

    private  ProductRepository productRepository;

    @GetMapping("/admin")
    public String adminDashboard(Model model) {
        List<Product> products = productRepository.findAll();
        model.addAttribute("products", products);
        return "admin-dashboard"; // admin-dashboard.html
    }
}
