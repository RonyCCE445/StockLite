package io.github.ronycce445.stocklite.category.service;

import io.github.ronycce445.stocklite.category.dto.CategoryRequest;
import io.github.ronycce445.stocklite.category.dto.CategoryResponse;
import io.github.ronycce445.stocklite.category.entity.Category;
import io.github.ronycce445.stocklite.category.repository.CategoryRepository;
import io.github.ronycce445.stocklite.exception.DuplicateResourceException;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;

    }



    public CategoryResponse createCategory(CategoryRequest request) {

        if (categoryRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Category already exists");
        }

        Category category = new Category();
        category.setName(request.getName()) ;
        category.setDescription(request.getDescription());

        Category savedCategory = categoryRepository.save(category);

        return new CategoryResponse(
                savedCategory.getId(),
                savedCategory.getName(),
                savedCategory.getDescription()
        );


    }

    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(category -> new CategoryResponse(
                        category.getId(),
                        category.getName(),
                        category.getDescription()
                ))
                .toList();
    }


}
