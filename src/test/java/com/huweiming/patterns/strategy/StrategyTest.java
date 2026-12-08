package com.huweiming.patterns.strategy;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StrategyTest {

    @Test
    void bubbleSortShouldSortCorrectly() {
        Sorter<Integer> sorter = new Sorter<>(new BubbleSortStrategy<Integer>());
        List<Integer> result = sorter.sort(Arrays.asList(5, 2, 8, 1, 9));
        assertEquals(Arrays.asList(1, 2, 5, 8, 9), result);
    }

    @Test
    void quickSortShouldSortCorrectly() {
        Sorter<Integer> sorter = new Sorter<>(new QuickSortStrategy<Integer>());
        List<Integer> result = sorter.sort(Arrays.asList(5, 2, 8, 1, 9));
        assertEquals(Arrays.asList(1, 2, 5, 8, 9), result);
    }

    @Test
    void shouldSwitchStrategy() {
        Sorter<Integer> sorter = new Sorter<>(new BubbleSortStrategy<Integer>());
        assertEquals("BubbleSort", sorter.getStrategyName());

        sorter.setStrategy(new QuickSortStrategy<>());
        assertEquals("QuickSort", sorter.getStrategyName());
    }
}
