
package io.github.ronycce445.stocklite.category.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryRequest {

    @NotBlank(message = "Category name is required")
    @Size(max = 80, message = "Category name cannot exceed 80 characters")
    private String name;

    @Size(max = 250, message = "Description cannot exceed 250 characters")
    private String description;
}
