package com.jakaria.kubernetes_spring_boot_demo.controller;

import com.jakaria.kubernetes_spring_boot_demo.dto.CategoryDto;
import com.jakaria.kubernetes_spring_boot_demo.service.ICategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final ICategoryService categoryService;

    @GetMapping
    public List<CategoryDto> getAllCategories(){
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public CategoryDto getCategoryById(@PathVariable Long id){
        return categoryService.getCategoryById(id);
    }

    @PostMapping
    public CategoryDto saveCategory(@RequestBody @Valid CategoryDto categoryDto){
        return categoryService.saveCategory(categoryDto);
    }
}
