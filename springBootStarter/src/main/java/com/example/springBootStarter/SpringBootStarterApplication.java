package com.example.springBootStarter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.json.BasicJsonParser;
import org.springframework.boot.json.JsonParser;
import org.springframework.context.annotation.Bean;

@SpringBootApplication(scanBasePackages = "com.example")
public class SpringBootStarterApplication {

	public static void main(String[] args) {
		var context = SpringApplication.run(SpringBootStarterApplication.class, args);
		OrderService order = context.getBean(OrderService.class);
		order.placeOrder();

	}
	//externalizing the json parser bean to be used in other classes 
	@Bean 
	public JsonParser getjsonParserBean() {
		return new BasicJsonParser();
	}

}
