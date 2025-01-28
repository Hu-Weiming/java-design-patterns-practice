package com.huweiming.patterns.state;

/**
 * State interface for order processing.
 */
public interface OrderState {
    void next(Order order);
    void prev(Order order);
    String getStatus();
}
