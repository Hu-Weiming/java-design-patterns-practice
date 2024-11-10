package com.huweiming.patterns.factory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationFactoryTest {

    private final NotificationFactory factory = new NotificationFactory();

    @Test
    void shouldCreateEmailNotification() {
        Notification notification = factory.createNotification("EMAIL");
        assertInstanceOf(EmailNotification.class, notification);
        assertEquals("EMAIL", notification.getType());
    }

    @Test
    void shouldCreateSmsNotification() {
        Notification notification = factory.createNotification("sms");
        assertInstanceOf(SmsNotification.class, notification);
    }

    @Test
    void shouldCreatePushNotification() {
        Notification notification = factory.createNotification("PUSH");
        assertInstanceOf(PushNotification.class, notification);
    }

    @Test
    void shouldThrowForUnknownType() {
        assertThrows(IllegalArgumentException.class, () -> factory.createNotification("UNKNOWN"));
    }
}
