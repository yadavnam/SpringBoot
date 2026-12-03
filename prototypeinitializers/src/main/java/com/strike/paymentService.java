package com.strike;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component 
@Lazy 
public class paymentService {

    orderService orderService;

    public paymentService(orderService orderService) {
        this.orderService = orderService;
        System.out.println("paymentService bean created");
    }
    public void pay() {
        System.out.println("paymentService pay method called");
        orderService.cancelorder();
    }
}
