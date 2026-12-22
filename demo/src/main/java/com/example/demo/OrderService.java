package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

// //@Component
 @Service
public class OrderService {

    NotificationService notification;
    PaymentService payment;

    // @Autowired
    // public OrderService(NotificationService notification, PaymentService payment) {
    //     this.notification = notification;
    //     this.payment = payment;
    // }


    // public OrderService(NotificationService notification){
    //     this.notification=notification;
    // } 

    public OrderService(Payment payment, NotificationService notificationService) {


        this.payment = (PaymentService) payment;
        this.notification = notificationService;
    }

    void placeOrder() {

        notification.sendNotification();
        // System.out.println("Order placed successfully");

    }

    void payOrder() {
        payment.pay();
    }
}


//Notes- when we use @service annotation then we don't need to create bean in AppConfig.java file. It will automatically create bean for that class.
//but when we use bean in AppConfig.java file then we don't need to use @service annotation in that class. It will automatically create bean for that class.
//so either we can use @service annotation or we can create bean in AppConfig.java file. We can't use both at the same time.