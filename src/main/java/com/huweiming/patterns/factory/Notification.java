package com.huweiming.patterns.factory;

public interface Notification {
    void send(String recipient, String message);
    String getType();
}
