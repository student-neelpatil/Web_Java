package com.neel.springboot1.DTO;

import jakarta.validation.constraints.NotBlank;

public class Studentdto {

    @NotBlank(message="name cannot be blank")
    private String name;
    
}
