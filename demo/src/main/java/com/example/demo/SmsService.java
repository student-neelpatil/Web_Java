package com.example.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class SmsService implements NotificationService{
    @Override
    public  void sendNotification(){
        System.out.println("sms sent successfully");


    }
}
