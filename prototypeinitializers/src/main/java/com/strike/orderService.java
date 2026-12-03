package com.strike;


import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component 
public class orderService {

    paymentService paymentService;

    public orderService(@Lazy paymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("orderService bean created");
    }

    public void placeorder(){
        paymentService.pay();
        System.out.println("orderService placeorder method called");
    }
    public void cancelorder(){
        System.out.println("orderService cancelorder method called");
    }
}
