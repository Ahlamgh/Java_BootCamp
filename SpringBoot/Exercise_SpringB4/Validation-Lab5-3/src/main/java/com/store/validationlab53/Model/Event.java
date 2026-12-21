package com.store.validationlab53.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Event {
    @NotEmpty
    @Size(min = 3,message = "id size should be >2")
    private String id;

    @NotEmpty
    @Size(min=16, message = "description size should be >15")
    private String description ;

    @NotNull
    @Positive
    @Max(26)
    private int capacity;


    //if we want to make this project only for new events we can use

    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
}
