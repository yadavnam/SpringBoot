package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(appconfig.class);

        // orderservice order = context.getBean(orderservice.class);
        // orderservice order2 = context.getBean(orderservice.class);

        // System.out.println(order == order2);
    }
}