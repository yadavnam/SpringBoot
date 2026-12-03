package com.example.Notification;

public class SMSNotificaion  implements NotificationService {
    @Override
    public void sendNotification() {
        System.out.println("SMS sent successfully....");
    }

}
