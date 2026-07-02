package com.jakaria.kubernetes_spring_boot_demo.repository;

import com.jakaria.kubernetes_spring_boot_demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
}
