package com.huweiming.patterns.chain;

public class LoggingHandler extends RequestHandler {

    @Override
    public String handle(Request request) {
        System.out.println("LoggingHandler: Logging request " + request);
        return super.handle(request);
    }
}
