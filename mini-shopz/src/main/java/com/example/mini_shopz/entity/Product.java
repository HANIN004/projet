package com.example.mini_shopz.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    @Column(length=4000)
    private String description;
    private double price;
    private int stock;
    private String imageUrl;
    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;

}
