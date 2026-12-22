package com.example.demo;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

// @Component
@Service
public class EmailService implements NotificationService{
    @Override
    public  void sendNotification(){
        System.out.println("Email sent successfully");


    }
}
