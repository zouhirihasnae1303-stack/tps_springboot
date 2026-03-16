package com.ecommerce.monolith.product.service;

import com.ecommerce.monolith.product.model.Category;
import com.ecommerce.monolith.product.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryService {
    private final CategoryRepository repository;

    @Transactional(readOnly = true)
    public List<Category> getAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Category getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + id));
    }

    public Category create(Category category) {
        return repository.save(category);
    }

    public Category update(Long id, Category details) {
        Category category = getById(id);
        category.setName(details.getName());
        category.setDescription(details.getDescription());
        return category;
    }

    public void delete(Long id) {
        repository.delete(getById(id));
    }
}