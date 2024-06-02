package com.huweiming.patterns.abstractfactory;

/**
 * Abstract Factory interface for creating UI component families.
 */
public interface UIFactory {
    Button createButton();
    TextField createTextField();
}
