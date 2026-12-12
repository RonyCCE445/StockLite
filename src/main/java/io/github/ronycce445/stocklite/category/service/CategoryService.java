package io.github.ronycce445.stocklite.category.service;

import io.github.ronycce445.stocklite.category.repository.CategoryRepository;
import org.springframework.stereotype.Service;


@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;

    }


}
