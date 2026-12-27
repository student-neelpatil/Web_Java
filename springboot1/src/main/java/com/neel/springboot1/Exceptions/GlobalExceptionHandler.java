package com.neel.springboot1.Exceptions;


import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@RestControllerAdvice
public class GlobalExceptionHandler {
    

    @ExceptionHandler(StudentExisted.class)
    public String handleexistedexception(StudentExisted ex){
        return ex.getMessage();
 
    }
}