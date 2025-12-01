package com.solid.principle.notification;

public class TelegramNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Telegram: " + message);
    }
}

