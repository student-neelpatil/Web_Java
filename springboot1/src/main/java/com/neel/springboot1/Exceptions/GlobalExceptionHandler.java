package com.neel.springboot1.Exceptions;


import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;


@RestControllerAdvice
public class GlobalExceptionHandler {
    

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<String> handleexistedexception(CustomException ex){
       
       return  ResponseEntity.status(ex.getStatus()).body(ex.getMessage());

 
    }
}