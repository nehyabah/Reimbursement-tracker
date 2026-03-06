package com.pm.expensetracker.service;

import com.pm.expensetracker.dto.CategoryResponse;
import com.pm.expensetracker.dto.CreateCategoryRequest;
import com.pm.expensetracker.exception.ResourceNotFoundException;
import com.pm.expensetracker.model.Category;
import com.pm.expensetracker.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    @Autowired
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream().map(this::toResponse).toList();
    }

    public CategoryResponse createCategory(CreateCategoryRequest request) {
        Category category = new Category(request.name(), request.description());
        Category saved = categoryRepository.save(category);
        return toResponse(saved);
    }

    public Category findCategoryOrThrow(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + id));
    }


    private CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getId(), category.getName(), category.getDescription());
    }


}



