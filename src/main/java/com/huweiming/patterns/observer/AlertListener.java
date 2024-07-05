package com.huweiming.patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class AlertListener implements EventListener {

    private final List<String> alerts = new ArrayList<>();

    @Override
    public void onEvent(String eventType, String data) {
        String alert = "[ALERT] " + eventType + " triggered: " + data;
        alerts.add(alert);
        System.out.println(alert);
    }

    public List<String> getAlerts() {
        return List.copyOf(alerts);
    }
}
