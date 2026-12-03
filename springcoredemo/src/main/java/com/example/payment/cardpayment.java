package com.example.payment;


import org.springframework.stereotype.Component;

@Component 
//@Qualifier ("cp")
public class cardpayment  implements paymentService {
    @Override
    public void pay() {
        System.out.println("Payment processed successfully using card payment.");
    }
}
