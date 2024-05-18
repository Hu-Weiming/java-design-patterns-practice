package com.huweiming.patterns.factory;

public class PushNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.println("Sending push notification to " + recipient + ": " + message);
    }

    @Override
    public String getType() {
        return "PUSH";
    }
}
