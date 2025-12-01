package com.solid.principle.notification;

public class SMSNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Send SMS: " + message);
    }
}

