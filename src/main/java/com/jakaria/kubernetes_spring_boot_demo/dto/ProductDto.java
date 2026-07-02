package com.jakaria.kubernetes_spring_boot_demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    @NotNull(message = "Product id cannot be blank")
    private UUID id;
    @NotBlank(message = "Product name cannot be blank")
    private String name;
    private String description;
    @Min(value = 1, message = "Price cannot be negative")
    private double price;
    @Min(value = 0, message = "Stock cannot be negative")
    private Long stock;

    @NotNull(message = "Category id cannot be blank")
    private Long categoryId;
}
