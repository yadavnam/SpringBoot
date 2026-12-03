package com.strike;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
//import org.springframework.beans.factory.DisposableBean;
//import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
//import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component 
@Scope ("prototype") 
public class cartService implements BeanNameAware , ApplicationContextAware  /*DisposableBean implements  InitializingBean*/{
    
    Map<Integer, String> mp ;

    public cartService(){
        mp = new HashMap<>();
        System.out.println("cartService constructor is called");
    }
    @Override
    public void setBeanName(String name) {
        System.out.println("bean name is " + name);
        
    }
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Application Contect name is " + applicationContext);
    }
    
    // @Override
    // public void afterPropertiesSet() throws Exception {
    //     System.out.println("Bean is ready");
    //     mp.put(1,"naman");
    //     mp.put(2,"Sanskaar");
    // }

    // public void Start(){
    //     System.out.println("Bean is ready");
    //     mp.put(1,"naman");
    //     mp.put(2,"Sanskaar");
    // }

    @PostConstruct 
    public void Start2(){
        System.out.println("Bean is ready");
        mp.put(1,"naman");
        mp.put(2,"Sanskaar");
    }
    public void addToCart(){
        System.out.println("Added to cart");
    }

    public String getvalue(int key){
        return mp.get(key);
    }

    // @Override
    // public void destroy() throws Exception {
    //     mp.clear();
    //     System.out.println("Bean is gettting distroyed");
    // }

    // public void end(){
    //     System.out.println("Bean is gettting distroyed");
    // }

    @PreDestroy  
    public void end(){
        System.out.println("Bean is getting destroyed");
    }
}
