package com.huweiming.patterns.factory;

/**
 * Factory Method pattern - creates notification objects based on type.
 */
public class NotificationFactory {

    public Notification createNotification(String type) {
        return switch (type.toUpperCase()) {
            case "EMAIL" -> new EmailNotification();
            case "SMS" -> new SmsNotification();
            case "PUSH" -> new PushNotification();
            default -> throw new IllegalArgumentException("Unknown notification type: " + type);
        };
    }
}
