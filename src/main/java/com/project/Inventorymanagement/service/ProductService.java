package com.project.Inventorymanagement.service;

import com.project.Inventorymanagement.dto.request.ProductRequest;
import com.project.Inventorymanagement.dto.response.PageResponse;
import com.project.Inventorymanagement.dto.response.ProductResponse;


public interface ProductService {

    ProductResponse create(ProductRequest request);
    ProductResponse getById(Long id);
    PageResponse<ProductResponse> getAll(int page, int size, String sort, String direction, String name);
    ProductResponse update(Long id,ProductRequest request);
    void delete(Long id);
}
