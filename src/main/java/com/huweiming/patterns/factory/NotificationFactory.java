package com.huweiming.patterns.factory;

/**
 * Factory Method pattern - creates notification objects based on type string.
 * <p>
 * This factory encapsulates the object creation logic, making it easy to add
 * new notification types without modifying client code.
 * </p>
 */
public class NotificationFactory {

    /**
     * Creates a notification instance based on the given type.
     *
     * @param type the notification type (EMAIL, SMS, or PUSH)
     * @return a new Notification instance
     * @throws IllegalArgumentException if the type is not recognized
     */
    public Notification createNotification(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Notification type cannot be null");
        }
        return switch (type.toUpperCase()) {
            case "EMAIL" -> new EmailNotification();
            case "SMS" -> new SmsNotification();
            case "PUSH" -> new PushNotification();
            default -> throw new IllegalArgumentException("Unknown notification type: " + type);
        };
    }
}
