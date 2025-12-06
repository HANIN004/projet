package com.example.mini_shopz.controller;


import com.example.mini_shopz.entity.CartItem;
import com.example.mini_shopz.entity.Product;
import com.example.mini_shopz.service.CartItemService;
import com.example.mini_shopz.service.CartService;
import com.example.mini_shopz.service.ProductService;
import com.example.mini_shopz.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@AllArgsConstructor
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final CartItemService cartItemService;
    private final ProductService productService;
    private final UserService userService;

    // Show cart
    @GetMapping
    public String showCart(HttpSession session, Model model) {
        List<CartItem> items = (List<CartItem>) session.getAttribute("guestCart");
        if (items == null) items = new ArrayList<>();
        model.addAttribute("cartItems", items);
        return "cart";
    }

    // Add product to cart (Guest session example)
    @GetMapping("/add/{productId}")
    public String addToCart(@PathVariable Long productId, HttpSession session) {
        List<CartItem> items = (List<CartItem>) session.getAttribute("guestCart");
        if (items == null) items = new ArrayList<>();

        Product product = productService.findById(productId);
        boolean found = false;
        for (CartItem item : items) {
            if (item.getProduct().getProductId().equals(productId)) {
                item.setQuantity(item.getQuantity() + 1);
                found = true;
                break;
            }
        }

        if (!found) {
            CartItem newItem = CartItem.builder()
                    .product(product)
                    .quantity(1)
                    .build();
            items.add(newItem);
        }

        session.setAttribute("guestCart", items);
        return "redirect:/cart";
    }
}

