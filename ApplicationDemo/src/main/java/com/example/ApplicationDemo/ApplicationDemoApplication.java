package com.example.ApplicationDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApplicationDemoApplication {

	public static void main(String[] args) {
		var context = SpringApplication.run(ApplicationDemoApplication.class, args);
		// PaymentGateway payment = context.getBean(PaymentGateway.class);

		// System.out.println("Payment Gateway Type: " + payment.getType());
		// System.out.println("Payment Gateway Retry Count: " + payment.getRetryCount());
		// System.out.println("Payment Gateway is Enabled: " + payment.isEnabled());
		// System.out.println("Payment Gateway TimeOut: " + payment.getTimeOut());
		// payment.print();
	}

}
