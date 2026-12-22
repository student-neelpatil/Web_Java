package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class EmailService implements NotificationService{
    @Override
    public  void sendNotification(){
        System.out.println("Email sent successfully");


    }
}
