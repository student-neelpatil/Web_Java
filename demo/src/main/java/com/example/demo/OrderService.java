package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
// import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.mysql.cj.x.protobuf.MysqlxCrud.Order;

// //@Component
 @Service
public class OrderService {

   
    NotificationService notification;
    PaymentService payment;


    // public OrderService(NotificationService notification){
    //     this.notification=notification;
    // } 

    @Autowired
      public OrderService(
            PaymentService payment,
           // @Qualifier("emailService")//or
            @Qualifier("es")NotificationService notification) {
        this.payment = payment;
        this.notification = notification;
    }

    // @Autowired
    // public OrderService(PaymentService payment){
    //    this.payment=payment;
    // }

    //create bean of OrderService and inject the dependencies PaymentService and NotificationService using setter injection.
 
    // @Autowired
    // public void setOrderService(PaymentService payment,NotificationService notification){
    //     this.payment=payment;
    //     this.notification=notification;
    // }

    // @Autowired
    // public void setNotification(NotificationService notification) {
    //     this.notification = notification;
    // }

    // @Autowired
    // public void setPayment(PaymentService payment) {
    //     this.payment = payment;
    // }
    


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