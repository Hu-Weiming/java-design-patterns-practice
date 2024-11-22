package com.huweiming.patterns.chain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChainTest {

    @Test
    void shouldHandleAuthRequest() {
        RequestHandler chain = new LoggingHandler();
        chain.setNext(new AuthenticationHandler())
             .setNext(new AuthorizationHandler());

        Request request = new Request("AUTH", "user-login", 1);
        String result = chain.handle(request);
        assertTrue(result.contains("Authenticated"));
    }

    @Test
    void shouldHandleAuthzRequest() {
        RequestHandler chain = new AuthenticationHandler();
        chain.setNext(new AuthorizationHandler());

        Request request = new Request("AUTHZ", "admin-access", 2);
        String result = chain.handle(request);
        assertTrue(result.contains("Authorized"));
    }

    @Test
    void shouldReturnDefaultForUnhandledRequest() {
        RequestHandler chain = new AuthenticationHandler();
        chain.setNext(new AuthorizationHandler());

        Request request = new Request("UNKNOWN", "test", 0);
        String result = chain.handle(request);
        assertTrue(result.contains("No handler"));
    }
}
