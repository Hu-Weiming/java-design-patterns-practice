package com.huweiming.patterns.state;

public class NewState implements OrderState {
    @Override
    public void next(Order order) {
        order.setState(new PaidState());
    }

    @Override
    public void prev(Order order) {
        System.out.println("Order is in its initial state.");
    }

    @Override
    public String getStatus() {
        return "NEW";
    }
}
