package com.store.capstone1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {

    @NotEmpty(message = "Id can not be empty")
    private String id;

    @NotEmpty(message = "username can not be empty")
    @Size(min = 6, message = "name size should be more than 5")
    private String username;

    @NotEmpty(message = "Password cannot be empty")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).{7,}$",
            message = "Must be more than 6 characters long and contain both letters and digits")
    private String password;

    @NotEmpty(message = "email can not be empty")
    @Email(message = "email must be valid")
    private String email ;

    @NotEmpty(message = "rolecan not be empty")
    @Pattern( regexp = "^(Admin|Customer)$", message = "Role must be either Admin or Customer")
    private String role;

    @NotNull(message = "balance can not be null")
    @Positive(message = "blance must be >0")
    private double balance;
}
