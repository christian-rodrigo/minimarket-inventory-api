package com.example.minimarkt.service;

import com.example.minimarkt.dto.CategoryResponse;
import com.example.minimarkt.dto.CreateCategoryRequest;
import com.example.minimarkt.entity.Category;
import com.example.minimarkt.entity.Product;
import com.example.minimarkt.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryResponse createCategory(CreateCategoryRequest request){
        Category category = new Category(request.getName());

        Category savedCategory = categoryRepository.save(category);

        return new CategoryResponse(savedCategory.getId(), savedCategory.getName());
    }

    public List<CategoryResponse> getAllCategories(){
        return categoryRepository.findAll()
                .stream()
                .map(category -> new CategoryResponse(
                        category.getId(),
                        category.getName()
                ))
                .toList();
    }
}
