package com.example.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

class Main {
   public static void main(String[] args) {
        //OrderService orderService = new OrderService();
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService orderservice=context.getBean(OrderService.class);


        orderservice.placeOrder();
        orderservice.payOrder();
      
     
   }
}
