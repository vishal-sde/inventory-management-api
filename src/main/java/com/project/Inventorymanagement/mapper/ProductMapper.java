package com.project.Inventorymanagement.mapper;

import com.project.Inventorymanagement.dto.request.ProductRequest;
import com.project.Inventorymanagement.dto.response.ProductResponse;
import com.project.Inventorymanagement.entity.Category;
import com.project.Inventorymanagement.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponse toResponse(Product product){
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stockQuantity(product.getQuantity())
                .categoryId(product.getCategory().getId())
                .categoryName(product.getCategory().getName())
                .build();
    }

    public Product toEntity(ProductRequest request, Category category){
        return Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .category(category)
                .build();
    }
}
