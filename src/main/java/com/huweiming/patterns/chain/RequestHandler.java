package com.huweiming.patterns.chain;

/**
 * Chain of Responsibility pattern - passes requests along a chain of handlers.
 */
public abstract class RequestHandler {

    private RequestHandler next;

    public RequestHandler setNext(RequestHandler next) {
        this.next = next;
        return next;
    }

    public String handle(Request request) {
        if (next != null) {
            return next.handle(request);
        }
        return "No handler could process: " + request;
    }
}
