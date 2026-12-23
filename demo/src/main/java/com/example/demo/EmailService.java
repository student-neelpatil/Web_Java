package com.example.demo;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

// @Component
@Service
@Qualifier("es") 
//here we can also add Qualifier at class level but it is not recommended to use Qualifier at class level because it will create confusion when we have multiple beans of same type. 
// So it is better use Qualifier at injection point level. 


public class EmailService implements NotificationService{
    @Override
    public  void sendNotification(){
        System.out.println("Email sent successfully");


    }
}
