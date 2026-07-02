package com.jakaria.kubernetes_spring_boot_demo.repository;

import com.jakaria.kubernetes_spring_boot_demo.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
