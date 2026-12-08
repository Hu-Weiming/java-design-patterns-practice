package com.huweiming.patterns.observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Observer pattern - manages event subscriptions and notifications.
 * <p>
 * Provides a publish-subscribe mechanism where listeners can subscribe to
 * specific event types and get notified when those events occur.
 * </p>
 */
public class EventManager {

    private final Map<String, List<EventListener>> listeners = new HashMap<>();

    /**
     * Subscribe a listener to a specific event type.
     *
     * @param eventType the type of event to listen for
     * @param listener  the listener to notify
     */
    public void subscribe(String eventType, EventListener listener) {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(listener);
    }

    /**
     * Unsubscribe a listener from a specific event type.
     *
     * @param eventType the type of event
     * @param listener  the listener to remove
     */
    public void unsubscribe(String eventType, EventListener listener) {
        List<EventListener> eventListeners = listeners.get(eventType);
        if (eventListeners != null) {
            eventListeners.remove(listener);
        }
    }

    /**
     * Notify all listeners subscribed to the given event type.
     * Subscription changes made by callbacks apply to subsequent notifications.
     *
     * @param eventType the type of event
     * @param data      the event data
     */
    public void notify(String eventType, String data) {
        List<EventListener> eventListeners = listeners.get(eventType);
        if (eventListeners != null) {
            for (EventListener listener : new ArrayList<>(eventListeners)) {
                listener.onEvent(eventType, data);
            }
        }
    }

    /**
     * Get the number of listeners for a specific event type.
     *
     * @param eventType the type of event
     * @return the number of registered listeners
     */
    public int getListenerCount(String eventType) {
        List<EventListener> eventListeners = listeners.get(eventType);
        return eventListeners == null ? 0 : eventListeners.size();
    }
}
