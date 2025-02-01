package com.huweiming.patterns.state;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StateTest {

    @Test
    void orderShouldProgressThroughStates() {
        Order order = new Order();
        assertEquals("NEW", order.getStatus());

        order.nextState();
        assertEquals("PAID", order.getStatus());

        order.nextState();
        assertEquals("SHIPPED", order.getStatus());

        order.nextState();
        assertEquals("DELIVERED", order.getStatus());
    }

    @Test
    void orderShouldGoBackToPreviousState() {
        Order order = new Order();
        order.nextState(); // PAID
        order.nextState(); // SHIPPED

        order.previousState(); // back to PAID
        assertEquals("PAID", order.getStatus());
    }

    @Test
    void deliveredOrderShouldStayDeliveredOnNext() {
        Order order = new Order();
        order.nextState(); // PAID
        order.nextState(); // SHIPPED
        order.nextState(); // DELIVERED
        order.nextState(); // Should stay DELIVERED
        assertEquals("DELIVERED", order.getStatus());
    }
}
