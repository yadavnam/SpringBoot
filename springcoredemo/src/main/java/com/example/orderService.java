package com.example;
import com.example.payment.paymentService;

//@Component
public class orderService {

    paymentService payment;

    public orderService( paymentService payment) {
        this.payment = payment;
    }

    public void placeOrder() {
        payment.pay();
        System.out.println("order Placed....");
    }
}
