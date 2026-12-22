package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

//@Component
@Service
public class OrderService {

    NotificationService notification;
    PaymentService payment;

    @Autowired
    public OrderService(NotificationService notification,PaymentService payment) {
        this.notification = notification;
          this.payment=payment;
    }

   

    void placeOrder() {

        notification.sendNotification();
        // System.out.println("Order placed successfully");
        
    }

    void payOrder(){
        payment.pay();
    }
}
