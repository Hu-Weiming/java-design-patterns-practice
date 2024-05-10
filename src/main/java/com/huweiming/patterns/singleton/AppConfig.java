package com.huweiming.patterns.singleton;

import java.util.HashMap;
import java.util.Map;

/**
 * Singleton using enum approach - the recommended way in Effective Java.
 */
public enum AppConfig {
    INSTANCE;

    private final Map<String, String> properties = new HashMap<>();

    public void setProperty(String key, String value) {
        properties.put(key, value);
    }

    public String getProperty(String key) {
        return properties.get(key);
    }

    public String getProperty(String key, String defaultValue) {
        return properties.getOrDefault(key, defaultValue);
    }

    public boolean containsProperty(String key) {
        return properties.containsKey(key);
    }
}
