package com.neel.springboot1.Controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.neel.springboot1.Entity.Student;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api")
public class StudentCOntroller {
    
    @PostMapping("/create")
    public void  createStudent(@RequestBody Student student) {
        
        
       
    }
    

}
