package com.huweiming.patterns.templatemethod;

import java.util.List;

/**
 * Template Method pattern - defines the skeleton of a data parsing algorithm.
 */
public abstract class DataParser {

    // Template method
    public final List<String> parseData(String rawData) {
        String validated = validateInput(rawData);
        List<String> tokens = tokenize(validated);
        List<String> processed = process(tokens);
        logResult(processed);
        return processed;
    }

    protected String validateInput(String data) {
        if (data == null || data.isBlank()) {
            throw new IllegalArgumentException("Input data cannot be empty");
        }
        return data.trim();
    }

    protected abstract List<String> tokenize(String data);

    protected abstract List<String> process(List<String> tokens);

    protected void logResult(List<String> result) {
        System.out.println("Parsed " + result.size() + " items");
    }
}
