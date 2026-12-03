package com.example;

import com.example.Notification.NotificationService; 
import com.example.Notification.SMSNotificaion;  

public class Main {
    public static void main(String[] args) {

        NotificationService notification = new SMSNotificaion();

        OrderService orderService = new OrderService(notification);
        orderService.placeOrder();
    }
}