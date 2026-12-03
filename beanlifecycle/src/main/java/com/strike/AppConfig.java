package com.strike;

import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@Configuration 
@ComponentScan
public class AppConfig {

    // @Bean (initMethod = "Start" , destroyMethod = "end")
    // public cartService getcart(){
    //     return new cartService();
    // }

    // @Bean (destroyMethod = "end")
    // public cartService getcart(){
    //     return new cartService();
    // }

}
