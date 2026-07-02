package com.jakaria.kubernetes_spring_boot_demo.mapper;

import com.jakaria.kubernetes_spring_boot_demo.dto.ProductDto;
import com.jakaria.kubernetes_spring_boot_demo.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(
        componentModel = "spring"
)
public interface ProductMapper {
    @Mapping(target = "categoryId", source = "category.id")
    ProductDto toProductDto(Product product);

    @Mapping(target = "category", ignore = true)
    Product toProduct(ProductDto productDto);
}
