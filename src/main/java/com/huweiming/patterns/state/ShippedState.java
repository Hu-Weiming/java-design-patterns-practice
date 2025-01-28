package com.huweiming.patterns.state;

public class ShippedState implements OrderState {
    @Override
    public void next(Order order) {
        order.setState(new DeliveredState());
    }

    @Override
    public void prev(Order order) {
        order.setState(new PaidState());
    }

    @Override
    public String getStatus() {
        return "SHIPPED";
    }
}
