package com.project.Inventorymanagement.service.impl;

import com.project.Inventorymanagement.dto.request.CategoryRequest;
import com.project.Inventorymanagement.dto.response.CategoryResponse;
import com.project.Inventorymanagement.dto.response.PageResponse;
import com.project.Inventorymanagement.entity.Category;
import com.project.Inventorymanagement.exception.DuplicateResourceException;
import com.project.Inventorymanagement.exception.ResourceNotFoundException;
import com.project.Inventorymanagement.mapper.CategoryMapper;
import com.project.Inventorymanagement.repository.CategoryRepository;
import com.project.Inventorymanagement.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponse create(CategoryRequest request){
        if(categoryRepository.existsByName(request.getName())){
            throw new DuplicateResourceException("Category with name " + request.getName() + "already exists");
        }
        Category saved = categoryRepository.save(categoryMapper.toEntity(request));
        return categoryMapper.toResponse(saved);
    }

    @Override
    public CategoryResponse getById(Long id){
        Category category = categoryRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Category not found!" + id));
        return categoryMapper.toResponse(category);
    }

    public PageResponse<CategoryResponse> getAll(int page,int size,String sort,String direction,String name){
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc")
                ?Sort.Direction.DESC
                :Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(page,size,Sort.by(sortDirection,sort));

        Page<Category> categoryPage;

        if (name != null && !name.isBlank()) {
            categoryPage = categoryRepository.findByNameContainingIgnoreCase(name, pageable);
        } else {
            categoryPage = categoryRepository.findAll(pageable);
        }

        List<CategoryResponse> content = categoryPage.getContent()
                .stream()
                .map(categoryMapper::toResponse)
                .toList();

        return PageResponse.<CategoryResponse>builder()
                .content(content)
                .pageNumber(categoryPage.getNumber())
                .pageSize(categoryPage.getSize())
                .totalElements(categoryPage.getTotalElements())
                .totalPages(categoryPage.getTotalPages())
                .last(categoryPage.isLast())
                .build();

    }
    @Override
    public CategoryResponse update(Long id, CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found" + id));
        boolean nameChanged = !category.getName().equalsIgnoreCase(request.getName());
        if(nameChanged && categoryRepository.existsByName(request.getName())){
            throw new DuplicateResourceException("Category with name" + request.getName() + "already exists.");
        }
        category.setName(request.getName());
        category.setDescription(request.getDescription());

        return categoryMapper.toResponse(categoryRepository.save(category));
    }
    @Override
    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category not found" + id);
        }
        categoryRepository.deleteById(id);
    }
}
