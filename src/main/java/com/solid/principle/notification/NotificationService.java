package com.solid.principle.notification;

public class NotificationService {

    private final Notifier notifier;  // depends on abstraction

    public NotificationService(Notifier notifier) {
        this.notifier = notifier;
    }

    public void notify(String message) {
        notifier.send(message);
    }
}
