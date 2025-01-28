package com.huweiming.patterns.state;

public class PaidState implements OrderState {
    @Override
    public void next(Order order) {
        order.setState(new ShippedState());
    }

    @Override
    public void prev(Order order) {
        order.setState(new NewState());
    }

    @Override
    public String getStatus() {
        return "PAID";
    }
}
