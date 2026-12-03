package com.example;

import org.springframework.context.annotation.Scope;
//@Component 
@Scope ("singleton")
public class orderservice {

    public void placeOrder() {
        System.out.println("order Placed....");
    }

    public orderservice() {
        System.out.println("order service created");
    }
}
