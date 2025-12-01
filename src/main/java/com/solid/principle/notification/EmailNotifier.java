package com.solid.principle.notification;

public class EmailNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Send Email: " + message);
    }
}

