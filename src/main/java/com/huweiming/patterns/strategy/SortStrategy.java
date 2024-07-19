package com.huweiming.patterns.strategy;

import java.util.List;

/**
 * Strategy interface for sorting algorithms.
 */
public interface SortStrategy<T extends Comparable<T>> {
    List<T> sort(List<T> data);
    String getName();
}
