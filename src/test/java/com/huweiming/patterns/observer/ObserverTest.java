package com.huweiming.patterns.observer;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {

    @Test
    void shouldFinishNotificationWhenListenerUnsubscribesItself() {
        EventManager manager = new EventManager();
        LoggingListener logger = new LoggingListener();
        EventListener oneTime = new EventListener() {
            @Override
            public void onEvent(String eventType, String data) {
                manager.unsubscribe(eventType, this);
            }
        };
        manager.subscribe("info", oneTime);
        manager.subscribe("info", logger);

        manager.notify("info", "first");
        manager.notify("info", "second");

        assertEquals(2, logger.getLogs().size());
        assertEquals(1, manager.getListenerCount("info"));
    }

    @Test
    void shouldNotifyNewSubscriptionsStartingWithTheNextEvent() {
        EventManager manager = new EventManager();
        List<String> calls = new ArrayList<>();
        manager.subscribe("info", (eventType, data) -> {
            calls.add("original");
            manager.subscribe(eventType, (type, value) -> calls.add("late"));
        });

        manager.notify("info", "first");
        assertEquals(List.of("original"), calls);

        manager.notify("info", "second");
        assertEquals(List.of("original", "original", "late"), calls);
    }

    @Test
    void shouldNotifySubscribedListeners() {
        EventManager manager = new EventManager();
        LoggingListener logger = new LoggingListener();
        AlertListener alerter = new AlertListener();

        manager.subscribe("error", logger);
        manager.subscribe("error", alerter);

        manager.notify("error", "Something went wrong");

        assertEquals(1, logger.getLogs().size());
        assertEquals(1, alerter.getAlerts().size());
    }

    @Test
    void shouldNotNotifyUnsubscribedListeners() {
        EventManager manager = new EventManager();
        LoggingListener logger = new LoggingListener();

        manager.subscribe("error", logger);
        manager.unsubscribe("error", logger);
        manager.notify("error", "test");

        assertTrue(logger.getLogs().isEmpty());
    }

    @Test
    void shouldTrackListenerCount() {
        EventManager manager = new EventManager();
        assertEquals(0, manager.getListenerCount("info"));

        manager.subscribe("info", new LoggingListener());
        assertEquals(1, manager.getListenerCount("info"));
    }
}
