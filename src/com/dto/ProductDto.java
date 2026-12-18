package com.dto;

// dto for products with category name
public record ProductDto(
        int id,
        String name,
        double price,
        String categoryName
) {
}
