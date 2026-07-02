package com.jakaria.kubernetes_spring_boot_demo.service;

import com.jakaria.kubernetes_spring_boot_demo.dto.CategoryDto;
import com.jakaria.kubernetes_spring_boot_demo.entity.Category;
import com.jakaria.kubernetes_spring_boot_demo.exception.ResourceNotFoundException;
import com.jakaria.kubernetes_spring_boot_demo.mapper.CategoryMapper;
import com.jakaria.kubernetes_spring_boot_demo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements ICategoryService{
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toCategoryDto)
                .toList();
    }

    @Override
    public CategoryDto getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .map(categoryMapper::toCategoryDto)
                .orElseThrow(() -> new ResourceNotFoundException(
                        """
                            Category not found with id: %d
                        """.formatted(id)
                ));
    }

    @Override
    public CategoryDto saveCategory(CategoryDto categoryDto) {
        Category save = categoryRepository.save(categoryMapper.toCategory(categoryDto));
        return categoryMapper.toCategoryDto(save);
    }
}
