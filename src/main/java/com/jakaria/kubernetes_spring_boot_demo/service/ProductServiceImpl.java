package com.jakaria.kubernetes_spring_boot_demo.service;

import com.jakaria.kubernetes_spring_boot_demo.dto.CategoryDto;
import com.jakaria.kubernetes_spring_boot_demo.dto.ProductDto;
import com.jakaria.kubernetes_spring_boot_demo.entity.Product;
import com.jakaria.kubernetes_spring_boot_demo.exception.ResourceAlreadyExistsException;
import com.jakaria.kubernetes_spring_boot_demo.exception.ResourceNotFoundException;
import com.jakaria.kubernetes_spring_boot_demo.mapper.CategoryMapper;
import com.jakaria.kubernetes_spring_boot_demo.mapper.ProductMapper;
import com.jakaria.kubernetes_spring_boot_demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {

    private final ProductRepository productRepository;
    private final ICategoryService categoryService;
    private final ProductMapper productMapper;
    private final CategoryMapper categoryMapper;

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toProductDto)
                .toList();
    }

    @Override
    public ProductDto getProductById(UUID id) {
        return productRepository.findById(id)
                .map(productMapper::toProductDto)
                .orElseThrow(() -> new ResourceNotFoundException(
                """
                    Product not found with id: %s
                """.formatted(id)
                ));
    }

    @Override
    public ProductDto saveProduct(ProductDto productDto) {
        if (isProductExists(productDto.getId())) {
            throw new ResourceAlreadyExistsException(
                    """
                        Product already exists with id: %s
                    """.formatted(productDto.getId())
            );
        }

        Product product = productMapper.toProduct(productDto);

        if (productDto.getCategoryId() != null) {
            CategoryDto category = categoryService.getCategoryById(productDto.getCategoryId());
            product.setCategory(categoryMapper.toCategory(category));
        }

        Product savedProduct = productRepository.save(product);
        return productMapper.toProductDto(savedProduct);

    }

    private boolean isProductExists(UUID id) {
        return productRepository.existsById(id);
    }
}
