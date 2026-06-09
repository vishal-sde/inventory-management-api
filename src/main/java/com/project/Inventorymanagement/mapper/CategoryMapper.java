package com.project.Inventorymanagement.mapper;

import com.project.Inventorymanagement.dto.request.CategoryRequest;
import com.project.Inventorymanagement.dto.response.CategoryResponse;
import com.project.Inventorymanagement.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public CategoryResponse toResponse(Category category){
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }

    public Category toEntity(CategoryRequest request){
        return Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
    }
}
