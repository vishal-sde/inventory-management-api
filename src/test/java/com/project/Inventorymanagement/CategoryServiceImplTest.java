package com.project.Inventorymanagement.service;

import com.project.Inventorymanagement.dto.request.CategoryRequest;
import com.project.Inventorymanagement.dto.response.CategoryResponse;
import com.project.Inventorymanagement.dto.response.PageResponse;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
public class CategoryServiceImplTest {
}
