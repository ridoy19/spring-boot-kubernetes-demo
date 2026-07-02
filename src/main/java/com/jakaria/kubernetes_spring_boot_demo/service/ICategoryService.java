package com.jakaria.kubernetes_spring_boot_demo.service;

import com.jakaria.kubernetes_spring_boot_demo.dto.CategoryDto;

import java.util.List;

public interface ICategoryService {
    List<CategoryDto> getAllCategories();

    CategoryDto getCategoryById(Long id);

    CategoryDto saveCategory(CategoryDto categoryDto);
}
