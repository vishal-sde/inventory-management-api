package com.project.Inventorymanagement.service.impl;

import com.project.Inventorymanagement.dto.request.ProductRequest;
import com.project.Inventorymanagement.dto.response.PageResponse;
import com.project.Inventorymanagement.dto.response.ProductResponse;
import com.project.Inventorymanagement.entity.Category;
import com.project.Inventorymanagement.entity.Product;
import com.project.Inventorymanagement.exception.DuplicateResourceException;
import com.project.Inventorymanagement.exception.ResourceNotFoundException;
import com.project.Inventorymanagement.mapper.ProductMapper;
import com.project.Inventorymanagement.repository.CategoryRepository;
import com.project.Inventorymanagement.repository.ProductRepository;
import com.project.Inventorymanagement.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponse create(ProductRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + request.getCategoryId()
                ));

        if (productRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException(
                    "Product with name '" + request.getName() + "' already exists"
            );
        }
        Product saved = productRepository.save(productMapper.toEntity(request,category));
        return productMapper.toResponse(saved);
    }

    @Override
    public ProductResponse getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id: " + id
                ));
        return productMapper.toResponse(product);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> getAll(int page,
    int size,
    String sort,
    String direction,
    String name) {

        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc")
                ?Sort.Direction.DESC
                :Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        Page<Product> productPage;

        if (name != null && !name.isBlank()) {
            productPage = productRepository.findByNameContainingIgnoreCase(name, pageable);
        } else {
            productPage = productRepository.findAll(pageable);
        }


        List<ProductResponse> content = productPage.getContent()
                .stream()
                .map(productMapper::toResponse)
                .toList();

        return PageResponse.<ProductResponse>builder()
                .content(content)
                .pageNumber(productPage.getNumber())
                .pageSize(productPage.getSize())
                .totalElements(productPage.getTotalElements())
                .totalPages(productPage.getTotalPages())
                .last(productPage.isLast())
                .build();

    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id: " + id
                ));
        boolean nameChanged = !product.getName().equalsIgnoreCase(request.getName());
        if(nameChanged && productRepository.existsByName(request.getName())){
            throw new DuplicateResourceException("Product with name" + request.getName() + "already exists");
        }

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + request.getCategoryId()
                ));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setCategory(category);

        return productMapper.toResponse(productRepository.save(product));
    }

    @Override
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Product not found with id: " + id
            );
        }
        productRepository.deleteById(id);
    }
}
