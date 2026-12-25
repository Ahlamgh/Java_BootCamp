package com.store.lab7.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Course {
    @NotEmpty(message = "Id can not be empty")
    private String id;

    @NotEmpty(message = "Course name can not be empty")
    @Size(min = 2, max = 150, message = "Course name should be between 2 and 150 ")
    private String name;

    @NotEmpty(message = "Teacher Id can not be empty")
    private String teacherId;

    @NotEmpty(message = "Assistant Id can not be empty")
    private String assistantId;

    @NotNull(message = "Start Date can not be null")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @NotNull(message = "End Date can not be null")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @NotNull(message = "Capacity can not be null")
    @PositiveOrZero(message = "Capacity should be >= 0")
    private int capacity;
}
