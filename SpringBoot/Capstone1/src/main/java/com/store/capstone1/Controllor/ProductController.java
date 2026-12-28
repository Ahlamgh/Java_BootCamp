package com.store.capstone1.Controllor;

import com.store.capstone1.Api.ApiResponse;
import com.store.capstone1.Model.Product;
import com.store.capstone1.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    public final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllProductService() {
        return ResponseEntity.status(200).body(productService.getAllProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        int result = productService.addProduct(product);
        if(result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("Category ID does not exist"));
        }else if(result == 2){
            return ResponseEntity.status(400).body(new ApiResponse("Product ID already exists"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Product added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String id, @RequestBody @Valid Product product,
                                           Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        int result = productService.updateProduct(id, product);
        if(result == 2){
            return ResponseEntity.status(400).body(new ApiResponse("Category ID does not exist"));
        }else if(result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Product updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct (@PathVariable String id){
        if(productService.deleteProduct(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Product deleted successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
    }
}
