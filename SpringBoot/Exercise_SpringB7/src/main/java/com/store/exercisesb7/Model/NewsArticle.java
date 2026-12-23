package com.store.exercisesb7.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {
    @NotEmpty(message = " id can not be empty")
    private String id;

    @NotEmpty(message = " title can not be empty")
    @Size(max=100,message = "title should be not greater than 100 ")
    private String title;

    @NotEmpty(message = " author can not be empty")
    @Size(min=4,max=20,message = "author should be between 4 and 20")
    private String author;

    @NotEmpty(message = " content can not be empty")
    @Size(min=200,message = "content should be greater than 200")
    private String content;

    @NotEmpty(message = " category can not be empty")
    @Pattern(regexp = "(politics|sports|technology)", message = "Category must be politics, sports, or technology")
    private String category;

    @NotEmpty(message = " imageUrl can not be empty")
    private String imageUrl;

    private boolean published = false;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishDate;

}
