package com.solid.principle.notification;

public class PushNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Send Push: " + message);
    }
}

