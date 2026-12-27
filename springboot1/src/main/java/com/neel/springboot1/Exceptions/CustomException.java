
package com.neel.springboot1.Exceptions;

import org.springframework.http.HttpStatus;

// public class StudentExisted extends RuntimeException{

//     public StudentExisted(String message){
//         super(message);
//     }
// }


public class CustomException extends RuntimeException{
    private final HttpStatus status;

    public CustomException(String message,HttpStatus status){
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }


}