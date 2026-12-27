package com.neel.springboot1.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Studentdto {

    @NotBlank(message="name cannot be blank")
    private String name;

    @NotNull(message = "age cannot be null")
    @Min(value=0,message="age cannot be less than 0")
    private Integer age;


    @Email(message="email should be valid")
    private String email;


    
}
