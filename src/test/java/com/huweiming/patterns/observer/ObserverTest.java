package com.huweiming.patterns.observer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {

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
