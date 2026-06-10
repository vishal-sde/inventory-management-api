package com.project.Inventorymanagement;
import com.project.Inventorymanagement.dto.request.ProductRequest;
import com.project.Inventorymanagement.dto.response.ProductResponse;
import com.project.Inventorymanagement.entity.Category;
import com.project.Inventorymanagement.entity.Product;
import com.project.Inventorymanagement.exception.DuplicateResourceException;
import com.project.Inventorymanagement.exception.ResourceNotFoundException;
import com.project.Inventorymanagement.mapper.ProductMapper;
import com.project.Inventorymanagement.repository.CategoryRepository;
import com.project.Inventorymanagement.repository.ProductRepository;
import com.project.Inventorymanagement.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {
    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product product;
    private ProductRequest productRequest;
    private ProductResponse productResponse;
    private Category category;

    @BeforeEach
    void setUp() {
        category = Category.builder()
                .id(1L)
                .name("Electronics")
                .build();

        productRequest = new ProductRequest();
        productRequest.setName("iPhone 15");
        productRequest.setDescription("Apple smartphone");
        productRequest.setPrice(999.99);
        productRequest.setQuantity(50);
        productRequest.setCategoryId(1L);

        product = Product.builder()
                .id(1L)
                .name("iPhone 15")
                .description("Apple smartphone")
                .price(999.99)
                .quantity(50)
                .category(category)
                .build();

        productResponse = ProductResponse.builder()
                .id(1L)
                .name("iPhone 15")
                .description("Apple smartphone")
                .price(999.99)
                .quantity(50)
                .categoryId(1L)
                .categoryName("Electronics")
                .build();
    }



    @Test
    void create_shouldReturnProductResponse_whenValidRequest() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(productRepository.existsByName("iPhone 15")).thenReturn(false);
        when(productMapper.toEntity(productRequest, category)).thenReturn(product);
        when(productRepository.save(product)).thenReturn(product);
        when(productMapper.toResponse(product)).thenReturn(productResponse);

        ProductResponse result = productService.create(productRequest);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("iPhone 15");
        assertThat(result.getPrice()).isEqualTo(999.99);
        assertThat(result.getCategoryName()).isEqualTo("Electronics");

        verify(productRepository).save(any(Product.class));
    }

    @Test
    void create_shouldThrowResourceNotFoundException_whenCategoryNotFound() {
        when(categoryRepository.findById(999L)).thenReturn(Optional.empty());
        productRequest.setCategoryId(999L);

        assertThatThrownBy(() -> productService.create(productRequest))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");

        verify(productRepository, never()).save(any());
    }

    @Test
    void create_shouldThrowDuplicateResourceException_whenNameAlreadyExists() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(productRepository.existsByName("iPhone 15")).thenReturn(true);

        assertThatThrownBy(() -> productService.create(productRequest))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("iPhone 15");

        verify(productRepository, never()).save(any());
    }


    @Test
    void getById_shouldReturnProductResponse_whenProductExists() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productMapper.toResponse(product)).thenReturn(productResponse);

        ProductResponse result = productService.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("iPhone 15");
    }

    @Test
    void getById_shouldThrowResourceNotFoundException_whenProductNotFound() {
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.getById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");
    }


    @Test
    void delete_shouldDeleteProduct_whenProductExists() {
        when(productRepository.existsById(1L)).thenReturn(true);
        doNothing().when(productRepository).deleteById(1L);

        productService.delete(1L);

        verify(productRepository, times(1)).deleteById(1L);
    }

    @Test
    void delete_shouldThrowResourceNotFoundException_whenProductNotFound() {
        when(productRepository.existsById(999L)).thenReturn(false);

        assertThatThrownBy(() -> productService.delete(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("999");

        verify(productRepository, never()).deleteById(any());
    }

}
