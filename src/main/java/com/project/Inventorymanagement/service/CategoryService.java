package com.project.Inventorymanagement.service;

import com.project.Inventorymanagement.dto.request.CategoryRequest;
import com.project.Inventorymanagement.dto.response.CategoryResponse;
import com.project.Inventorymanagement.dto.response.PageResponse;
import org.springframework.stereotype.Service;


@Service
public interface CategoryService {
    CategoryResponse create(CategoryRequest request);
    CategoryResponse getById(Long id);
    PageResponse<CategoryResponse> getAll(int page,int size,String sort,String direction,String name);
    CategoryResponse update(Long id,CategoryRequest request);
    void delete(Long id);
}
