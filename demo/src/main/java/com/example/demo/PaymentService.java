package com.example.demo;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

// @Component
@Service
public class PaymentService implements Payment {
    @Override
    public void pay(){
        System.out.println("payment succesfully created ");
    }
}
