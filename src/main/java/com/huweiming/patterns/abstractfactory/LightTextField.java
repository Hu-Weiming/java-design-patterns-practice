package com.huweiming.patterns.abstractfactory;

public class LightTextField implements TextField {
    @Override
    public void render() {
        System.out.println("Rendering light-themed text field");
    }

    @Override
    public String getStyle() {
        return "light";
    }
}
