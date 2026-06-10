package com.project.Inventorymanagement;

import com.project.Inventorymanagement.dto.request.CategoryRequest;
import com.project.Inventorymanagement.dto.response.CategoryResponse;
import com.project.Inventorymanagement.entity.Category;
import com.project.Inventorymanagement.exception.DuplicateResourceException;
import com.project.Inventorymanagement.exception.ResourceNotFoundException;
import com.project.Inventorymanagement.mapper.CategoryMapper;
import com.project.Inventorymanagement.repository.CategoryRepository;
import com.project.Inventorymanagement.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class CategoryServiceImplTest {

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private CategoryMapper categoryMapper;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    private Category category;
    private CategoryRequest categoryRequest;
    private CategoryResponse categoryResponse;

    @BeforeEach
    void setUp(){
        categoryRequest = new CategoryRequest();
        categoryRequest.setName("Electronics");
        categoryRequest.setDescription("Electronic items");

        category = Category.builder()
                .id(1L)
                .name("Electronics")
                .description("Electronic items")
                .build();

        categoryResponse = CategoryResponse.builder()
                .id(1L)
                .name("Electronics")
                .description("Electronic items")
                .build();
    }



    @Test
    void create_shouldReturnCategoryResponse_whenNameIsUnique() {
        // ARRANGE — set up what fakes return
        when(categoryRepository.existsByName("Electronics")).thenReturn(false);
        when(categoryMapper.toEntity(categoryRequest)).thenReturn(category);
        when(categoryRepository.save(category)).thenReturn(category);
        when(categoryMapper.toResponse(category)).thenReturn(categoryResponse);


        CategoryResponse result = categoryService.create(categoryRequest);


        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Electronics");
        assertThat(result.getId()).isEqualTo(1L);


        verify(categoryRepository).save(any(Category.class));
    }

    @Test
    void create_shouldThrowDuplicateResourceException_whenNameAlreadyExists() {

        when(categoryRepository.existsByName("Electronics")).thenReturn(true);


        assertThatThrownBy(() -> categoryService.create(categoryRequest))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("Electronics");


        verify(categoryRepository, never()).save(any());
    }



    @Test
    void getById_shouldReturnCategoryResponse_whenCategoryExists() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(categoryMapper.toResponse(category)).thenReturn(categoryResponse);

        CategoryResponse result = categoryService.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Electronics");
    }

    @Test
    void getById_shouldThrowResourceNotFoundException_whenCategoryNotFound() {
        when(categoryRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> categoryService.getById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");
    }



    @Test
    void update_shouldReturnUpdatedCategory_whenCategoryExists() {
        CategoryRequest updateRequest = new CategoryRequest();
        updateRequest.setName("Electronics Updated");
        updateRequest.setDescription("Updated description");

        Category updatedCategory = Category.builder()
                .id(1L)
                .name("Electronics Updated")
                .description("Updated description")
                .build();

        CategoryResponse updatedResponse = CategoryResponse.builder()
                .id(1L)
                .name("Electronics Updated")
                .description("Updated description")
                .build();

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(categoryRepository.save(any(Category.class))).thenReturn(updatedCategory);
        when(categoryMapper.toResponse(updatedCategory)).thenReturn(updatedResponse);

        CategoryResponse result = categoryService.update(1L, updateRequest);

        assertThat(result.getName()).isEqualTo("Electronics Updated");
        assertThat(result.getDescription()).isEqualTo("Updated description");
    }

    @Test
    void update_shouldThrowResourceNotFoundException_whenCategoryNotFound() {
        when(categoryRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> categoryService.update(999L, categoryRequest))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");

        verify(categoryRepository, never()).save(any());
    }



    @Test
    void delete_shouldDeleteCategory_whenCategoryExists() {
        when(categoryRepository.existsById(1L)).thenReturn(true);
        doNothing().when(categoryRepository).deleteById(1L);

        categoryService.delete(1L);

        verify(categoryRepository, times(1)).deleteById(1L);
    }

    @Test
    void delete_shouldThrowResourceNotFoundException_whenCategoryNotFound() {
        when(categoryRepository.existsById(999L)).thenReturn(false);

        assertThatThrownBy(() -> categoryService.delete(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");

        verify(categoryRepository, never()).deleteById(any());
    }

}
