package com.example.payment;


//@Component 
//@Qualifier ("up")
public class upipaymnet implements paymentService{
    @Override 
    public void pay(){
        System.out.println("Payment processed successfully using UPI payment.");
    }
}
