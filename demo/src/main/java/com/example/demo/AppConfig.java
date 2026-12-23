package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan(basePackages = "com.example.demo")
public class AppConfig {
 
    // @Bean

    // public OrderService orderService(Payment payment, NotificationService notificationService) {
    //     return new OrderService(payment, notificationService);
    // }

    // //here we create a bean of OrderService and inject the dependencies PaymentService and NotificationService using constructor injection.

    //  @Bean
    //  public OrderService creatOrderService(PaymentService payment,NotificationService notification){
    //           OrderService orderservice=new OrderService(payment,notification);
    //           orderservice.setPayment(payment);
    //           orderservice.setNotification(notification);
    //           return orderservice;
    //  }
   

}
  

  


