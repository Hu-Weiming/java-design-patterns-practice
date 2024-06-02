package com.huweiming.patterns.abstractfactory;

public class DarkButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering dark-themed button");
    }

    @Override
    public String getStyle() {
        return "dark";
    }
}
