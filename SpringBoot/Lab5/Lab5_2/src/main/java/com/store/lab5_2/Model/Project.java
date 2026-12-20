package com.store.lab5_2.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {

    private String id;
    private String title;
    private String description;
    private String status;
    private String companyName;
}
