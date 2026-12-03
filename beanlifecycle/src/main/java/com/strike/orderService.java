package com.strike;

import org.springframework.stereotype.Component;

@Component 
public class orderService {
    paymentService paymentService ;

    public orderService ( paymentService paymentService){
        this.paymentService = paymentService;
    }

    public  void placeOrder(){
        System.out.println("order placed");
        paymentService.pay();
    }
}
