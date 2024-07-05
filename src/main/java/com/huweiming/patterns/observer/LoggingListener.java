package com.huweiming.patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class LoggingListener implements EventListener {

    private final List<String> logs = new ArrayList<>();

    @Override
    public void onEvent(String eventType, String data) {
        String logEntry = "[LOG] " + eventType + ": " + data;
        logs.add(logEntry);
        System.out.println(logEntry);
    }

    public List<String> getLogs() {
        return List.copyOf(logs);
    }
}
