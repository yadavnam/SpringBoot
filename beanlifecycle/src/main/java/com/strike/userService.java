package com.strike;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
//import org.springframework.stereotype.Component;

//@Component ("userbaba")
public class userService implements BeanNameAware  , ApplicationContextAware{
    public userService(){
        System.out.println("user service constructor called");
    }
    @Override 
    public void setBeanName(String name){
        System.out.println("bean name is " + name);
    }
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Application Contect name is " + applicationContext);
    }
    
}
