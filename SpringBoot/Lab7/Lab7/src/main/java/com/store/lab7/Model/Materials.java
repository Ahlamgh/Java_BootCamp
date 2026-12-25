package com.store.lab7.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Materials {

    @NotEmpty(message = "Id can not be empty")
    private String id;

    @NotEmpty(message = "description can not be empty")
    @Size(max=200,message = ("description should not be greater 200"))
    private String description;

    @NotEmpty(message = "Course Id can not be empty")
    private String courseId;

    @NotEmpty(message = "Category can not be empty")
    @Pattern(regexp = "Exam|Lecture|Assignment", message = "Category must be Exam, Lecture or Assignment")
    private String category;


    @NotEmpty(message = "urlChapter can not be empty")
    private String urlChapter;


    @NotNull(message = "Available date cannot be null")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate availableDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate closingDate;

}
