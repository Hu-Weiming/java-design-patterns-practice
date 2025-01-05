package com.huweiming.patterns.abstractfactory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AbstractFactoryTest {

    @Test
    void darkFactoryShouldCreateDarkComponents() {
        UIFactory factory = new DarkThemeFactory();
        Button button = factory.createButton();
        TextField textField = factory.createTextField();

        assertEquals("dark", button.getStyle());
        assertEquals("dark", textField.getStyle());
    }

    @Test
    void lightFactoryShouldCreateLightComponents() {
        UIFactory factory = new LightThemeFactory();
        Button button = factory.createButton();
        TextField textField = factory.createTextField();

        assertEquals("light", button.getStyle());
        assertEquals("light", textField.getStyle());
    }

    @Test
    void componentsShouldRenderWithoutError() {
        UIFactory factory = new DarkThemeFactory();
        assertDoesNotThrow(() -> factory.createButton().render());
        assertDoesNotThrow(() -> factory.createTextField().render());
    }
}
