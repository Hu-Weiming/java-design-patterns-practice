package com.huweiming.patterns.chain;

public class AuthenticationHandler extends RequestHandler {

    @Override
    public String handle(Request request) {
        if ("AUTH".equals(request.getType())) {
            return "AuthenticationHandler: Authenticated request - " + request.getContent();
        }
        return super.handle(request);
    }
}
