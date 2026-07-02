package com.jakaria.kubernetes_spring_boot_demo.service;

import com.jakaria.kubernetes_spring_boot_demo.dto.ProductDto;

import java.util.List;
import java.util.UUID;

public interface IProductService {
    List<ProductDto> getAllProducts();

    ProductDto getProductById(UUID id);

    ProductDto saveProduct(ProductDto productDto);
}
