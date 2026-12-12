package io.github.ronycce445.stocklite.category.repository;

import io.github.ronycce445.stocklite.category.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long>
{

    boolean existsByName(String name);

}
