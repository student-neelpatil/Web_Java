package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class PaymentService implements Payment {
    @Override
    public void pay(){
        System.out.println("payment succesfully created ");
    }
}
