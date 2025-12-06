package com.example.mini_shopz.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @Column(nullable=false,unique=true)
    private String username;
    @Column(nullable = false,unique=true)
    private String email;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    private String role ;
    @OneToMany(mappedBy="user",cascade = CascadeType.ALL)
    private Cart cart;

}
