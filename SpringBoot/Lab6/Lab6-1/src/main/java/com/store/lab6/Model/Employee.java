package com.store.lab6.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Employee {
    @NotEmpty
    @Size(min = 3, message = "ID must be more than 2 characters")
    private String id;


    @NotEmpty
    @Size(min = 5, message = "Name must be more than 4 characters")
    @Pattern(regexp = "^[\\p{L}]+$", message = "Name must contain letters only")
    private String name;

    @NotEmpty
    @Email(message = "Email must be valid")
    private String email;


    @NotEmpty
    @Pattern(regexp = "^05[0-9]{8}$", message = "Phone number must start with 05 and contain 10 digits")
    private String phoneNumber;


    @NotNull
    @Min(value = 26, message = "Age must be more than 25")
    private int age;


    @NotEmpty
    @Pattern(regexp = "^(supervisor|coordinator)$", message = "Position must be supervisor or coordinator")
    private String position;

    private boolean onLeave = false;

    @NotNull
    @PastOrPresent(message = "Hire date must be today or in the past")
    private LocalDate hireDate;


    @NotNull
    @PositiveOrZero(message = "Annual leave cannot be negative")
    private int annualLeave;

}
