package com.ecommerce.project.controller;

import com.ecommerce.project.config.AppConstants;
import com.ecommerce.project.payload.CategoryDTO;
import com.ecommerce.project.payload.CategoryResponse;
import com.ecommerce.project.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CategoryController {

    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/public/categories")
    public ResponseEntity<CategoryResponse> getAllCategories(@RequestParam(name="pageNumber" ,defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
                                                             @RequestParam(name="pageSize" , defaultValue = AppConstants.PAGE_SIZE , required = false) Integer pagSize,
                                                             @RequestParam(name="sortBy",defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
                                                             @RequestParam(name="sortOrder",defaultValue = AppConstants.SORT_DIR, required = false) String sortOrder)
    {
        return new ResponseEntity<>(categoryService.getAllCategories(pageNumber,pagSize,sortOrder,sortBy),HttpStatus.OK);
    }

    @PostMapping("/admin/categories")
    public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO categoryDTO){
        CategoryDTO createdCategory = categoryService.createCategory(categoryDTO);
        return  new ResponseEntity<>(createdCategory, HttpStatus.OK);
    }

    @DeleteMapping("/admin/categories/{categoryID}")
    public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable Long categoryID){
        CategoryDTO delCategoryDTO = categoryService.deleteCategory( categoryID);
       return new ResponseEntity<>(delCategoryDTO,HttpStatus.OK);
    }

    @PutMapping("/admin/categories/{categoryID}")
    public ResponseEntity<CategoryDTO> updateCategory(@RequestBody CategoryDTO categoryDTO, @PathVariable Long categoryID){
            CategoryDTO savedCategory = categoryService.updateCategory(categoryDTO,  categoryID);
            return new ResponseEntity<>(savedCategory, HttpStatus.OK);
    }
}
