package com.huweiming.patterns.strategy;

import java.util.List;

/**
 * Context class that uses a sorting strategy.
 */
public class Sorter<T extends Comparable<T>> {

    private SortStrategy<T> strategy;

    public Sorter(SortStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SortStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public List<T> sort(List<T> data) {
        System.out.println("Sorting with " + strategy.getName());
        return strategy.sort(data);
    }

    public String getStrategyName() {
        return strategy.getName();
    }
}
