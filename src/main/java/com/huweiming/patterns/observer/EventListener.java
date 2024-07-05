package com.huweiming.patterns.observer;

public interface EventListener {
    void onEvent(String eventType, String data);
}
