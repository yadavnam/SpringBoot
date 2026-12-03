package com.strike;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext Context = new AnnotationConfigApplicationContext(AppConfig.class);
        orderService orderService = Context.getBean(orderService.class);

        System.out.println("PaymentService bean is not created yet because it is lazy loaded");
        // paymentService paymentService = Context.getBean(paymentService.class);
        orderService.placeorder();

    }
}