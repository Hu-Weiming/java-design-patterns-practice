package com.huweiming.patterns.state;

/**
 * State pattern context - an order that transitions through states.
 */
public class Order {

    private OrderState state;

    public Order() {
        this.state = new NewState();
    }

    void setState(OrderState state) {
        this.state = state;
    }

    public void nextState() {
        state.next(this);
    }

    public void previousState() {
        state.prev(this);
    }

    public String getStatus() {
        return state.getStatus();
    }
}
