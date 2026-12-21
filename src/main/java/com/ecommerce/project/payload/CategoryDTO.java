package com.ecommerce.project.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDTO {
    private Long categoryID;
    @NotBlank(message = "Category Name must be provided")
    @Size(min = 5, message = "Category name must contain at least 5 characters")
    private String categoryName;
}
