package com.huweiming.patterns.chain;

public class AuthorizationHandler extends RequestHandler {

    @Override
    public String handle(Request request) {
        if ("AUTHZ".equals(request.getType())) {
            return "AuthorizationHandler: Authorized request - " + request.getContent();
        }
        return super.handle(request);
    }
}
