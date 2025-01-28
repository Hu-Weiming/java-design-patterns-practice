package com.huweiming.patterns.state;

public class DeliveredState implements OrderState {
    @Override
    public void next(Order order) {
        System.out.println("Order is already delivered.");
    }

    @Override
    public void prev(Order order) {
        order.setState(new ShippedState());
    }

    @Override
    public String getStatus() {
        return "DELIVERED";
    }
}
