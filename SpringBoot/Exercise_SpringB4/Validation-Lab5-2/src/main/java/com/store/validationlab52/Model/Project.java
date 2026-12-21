package com.store.validationlab52.Model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {

    @NotEmpty
    @Size(min=3, message = "id size should be >2")
    private String id;

    @NotEmpty
    @Size(min=9, message = "title size should be >8")
    private String title;

    @NotEmpty
    @Size(min=16, message = "description size should be >15")
    private String description ;

    @NotEmpty
    @Pattern(regexp = "^(not started|in progress|completed)$",flags = Pattern.Flag.CASE_INSENSITIVE,
            message = "status should be not started, in progress, or completed")
    private String status;

    @NotEmpty
    @Size(min=7, message = "company name size should be >6")
    private String companyName;
}
