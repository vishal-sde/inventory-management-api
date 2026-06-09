package com.project.Inventorymanagement.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequest {

    @NotBlank(message = "Product name is required")
    @Size(min = 2,max = 200,message = "Name must be between 2 and 200 characters")
    private String name;

    @Size(max=1000,message = "Description cannot exceed 1000 characters")
    private String description;

    @Positive(message = "Price must be greater than zero")
    @NotNull(message = "Price is required")
    private Double price;

    @NotNull(message = "Quantity is required")
    @Min(value = 0,message = "Quantity cannot be negative")
    private Integer quantity;

    @NotNull(message = "categoryId is required")
    private Long categoryId;

}
