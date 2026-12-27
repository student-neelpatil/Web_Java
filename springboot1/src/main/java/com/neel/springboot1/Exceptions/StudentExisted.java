
package com.neel.springboot1.Exceptions;

public class StudentExisted extends RuntimeException{

    public StudentExisted(String message){
        super(message);
    }
}