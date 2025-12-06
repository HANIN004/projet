package com.example.mini_shopz.controller;

import com.example.mini_shopz.entity.Category;
import com.example.mini_shopz.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@AllArgsConstructor
public class UserController {
    private  CategoryRepository categoryRepository;
    @GetMapping("/home")
    public String userHome(Model model) {
        List<Category> categories = categoryRepository.findAll();
        model.addAttribute("categories", categories);
        return "home";
    }
}
