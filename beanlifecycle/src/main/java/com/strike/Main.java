package com.strike;

//import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
       ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

    //    orderService order = context.getBean(orderService.class);
    //    order.placeOrder();

    cartService cart = context.getBean(cartService.class);
    System.out.println(cart.getvalue(1));

    context.close();
    }
}