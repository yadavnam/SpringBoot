package com.example.ApplicationDemo;

//import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component 
public class PaymentGateway {

    // @Value ("${PaymentGateway.type:RazorPay}")
    // private String type;
    // @Value ("${PaymentGateway.retryCount:3}")
    // private int retryCount;

    // public PaymentGateway(@Value("${PaymentGateway.type}") String type,
    //                     @Value("${PaymentGateway.retryCount}") int retryCount) {
    //     this.type = type;
    //     this.retryCount = retryCount;
    // }

    // public String getType() {
    //     return type;
    // }

    // public void setType(String type) {
    //     this.type = type;
    // }

    // public int getRetryCount() {
    //     return retryCount;
    // }

    // public void setRetryCount(int retryCount) {
    //     this.retryCount = retryCount;
    // }    

    private PaymentProperties paymentProperties ;

    public PaymentGateway(PaymentProperties paymentproperties){
        this.paymentProperties = paymentproperties;
    }

    public String getType() {
        return paymentProperties.getType();
    }
    public int getRetryCount() {
        return paymentProperties.getRetryCount();
    }   
    public boolean isEnabled() {
        return paymentProperties.isEnabled();
    }
    public int getTimeOut() {
        return paymentProperties.getTimeOut();
    }
    public void print() {
        System.out.println("Payment Gateway Type: " + getType());
        System.out.println("Payment Gateway Retry Count: " + getRetryCount());
        System.out.println("Payment Gateway is Enabled: " + isEnabled());
        System.out.println("Payment Gateway TimeOut: " + getTimeOut());
    }
}
