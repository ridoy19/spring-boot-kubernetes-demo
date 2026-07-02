package com.jakaria.kubernetes_spring_boot_demo.mapper;

import com.jakaria.kubernetes_spring_boot_demo.dto.CategoryDto;
import com.jakaria.kubernetes_spring_boot_demo.entity.Category;
import org.mapstruct.Mapper;

@Mapper(
        componentModel = "spring"
)
public interface CategoryMapper {
    CategoryDto toCategoryDto(Category category);
    Category toCategory(CategoryDto categoryDto);
}
