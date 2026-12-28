package com.store.capstone1.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    @NotEmpty(message = "Id can not be empty")
    private String id;

    @NotEmpty(message = "name can not be empty")
    @Size(min = 4, message = "name size should be more than 3")
    private String name;

    @NotNull(message = "Price can not be null")
    @Positive(message = "price must be >0")
    private double price;


    @NotEmpty(message = "Category Id can not be empty")
    private String categoryId;

}
