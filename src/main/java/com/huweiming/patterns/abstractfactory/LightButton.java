package com.huweiming.patterns.abstractfactory;

public class LightButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering light-themed button");
    }

    @Override
    public String getStyle() {
        return "light";
    }
}
