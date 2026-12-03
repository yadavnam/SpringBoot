package com.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.example.payment.cardpayment;
import com.example.payment.upipaymnet;
import com.example.payment.paymentService;

@Configuration 
@ComponentScan("com.example") 
public class appconfi {

    @Bean 
    public user user(){
        return new user("Naman", 21);
    }

    @Bean 
    //@primary
    @Qualifier ("cp")
    public paymentService createcardpayment(){
        return new cardpayment();
    }

    @Bean 
    @Qualifier ("upi")
    public paymentService craeteupipayment(){
        return new upipaymnet();
    }

    @Bean
    public orderService createoredrservice(@Qualifier ("upi") paymentService payment){
        return new orderService(payment);
    }


}
