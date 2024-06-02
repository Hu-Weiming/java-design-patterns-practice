package com.huweiming.patterns.abstractfactory;

public class DarkTextField implements TextField {
    @Override
    public void render() {
        System.out.println("Rendering dark-themed text field");
    }

    @Override
    public String getStyle() {
        return "dark";
    }
}
