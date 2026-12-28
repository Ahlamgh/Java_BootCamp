package com.store.capstone1.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Category {

    @NotEmpty(message = "Id can not be empty")
    private String id;

    @NotEmpty(message = "name can not be empty")
    @Size(min = 4, message = "name size should be more than 3")
    private String name;
}
