package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class appconfig {
    @Bean
    public orderservice getorder(){
        return new orderservice();
    }

    @Bean
    public orderservice getorder2(){
        return new orderservice();
    }
}
