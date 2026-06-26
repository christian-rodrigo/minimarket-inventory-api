package com.example.minimarkt.controller;

import com.example.minimarkt.dto.CategoryResponse;
import com.example.minimarkt.dto.CreateCategoryRequest;
import com.example.minimarkt.entity.Category;
import com.example.minimarkt.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public CategoryResponse createCategory(@RequestBody @Valid CreateCategoryRequest request){
        return categoryService.createCategory(request);
    }

    @GetMapping
    public List<CategoryResponse> getAllCategories(){
        return categoryService.getAllCategories();
    }
}
