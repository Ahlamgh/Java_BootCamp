package com.store.capstone1.Controllor;

import com.store.capstone1.Api.ApiResponse;
import com.store.capstone1.Model.Category;
import com.store.capstone1.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCategory(){
        return ResponseEntity.status(200).body(categoryService.getAllCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(categoryService.addCategory(category)){
            return ResponseEntity.status(200).body(new ApiResponse("Category added Successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Category already exist"));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable String id, @RequestBody @Valid Category category
                                                        , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(categoryService.updateCategory(id,category)){
            return ResponseEntity.status(200).body(new ApiResponse("Category updated Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category not Found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable String id){
        if(categoryService.deleteCategory(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Category deleted Successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category not Found"));
    }
}
