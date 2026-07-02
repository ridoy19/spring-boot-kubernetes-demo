package com.jakaria.kubernetes_spring_boot_demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Product {
    @Id
    private UUID id;
    private String name;
    private String description;
    private double price;
    private Long stock;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
