package com.automation.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private String name;
    private String job;
    private String email;
    private String first_name;
    private String last_name;
    private String avatar;
    private Integer id;
}
