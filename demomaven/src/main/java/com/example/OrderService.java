package com.example;

import com.example.Notification.NotificationService;

public class OrderService {

    NotificationService notificationService;

    public OrderService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void placeOrder() {
        System.out.println("order Placed....");
        notificationService.sendNotification();
    }

    public void nothing() {
        System.out.println("nothing....");
    }


    
}
