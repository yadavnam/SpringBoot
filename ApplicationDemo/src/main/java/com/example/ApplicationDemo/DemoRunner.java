package com.example.ApplicationDemo;

import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

@Component 
public class DemoRunner implements CommandLineRunner /*ApplicationRunner*/{

    PaymentGateway paymentgateway;
    public DemoRunner(PaymentGateway paymentgateway){
        this.paymentgateway = paymentgateway;
    }


    // @Override 
    // public void run(org.springframework.boot.ApplicationArguments args) throws Exception {
    //     paymentgateway.print();
    // }

    @Override
    public void run(String... args) throws Exception {
        paymentgateway.print();
    }
}
