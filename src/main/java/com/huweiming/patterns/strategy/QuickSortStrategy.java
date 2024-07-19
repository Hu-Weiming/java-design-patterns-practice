package com.huweiming.patterns.strategy;

import java.util.ArrayList;
import java.util.List;

public class QuickSortStrategy<T extends Comparable<T>> implements SortStrategy<T> {

    @Override
    public List<T> sort(List<T> data) {
        List<T> result = new ArrayList<>(data);
        quickSort(result, 0, result.size() - 1);
        return result;
    }

    private void quickSort(List<T> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    private int partition(List<T> list, int low, int high) {
        T pivot = list.get(high);
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (list.get(j).compareTo(pivot) <= 0) {
                i++;
                T temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }
        T temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);
        return i + 1;
    }

    @Override
    public String getName() {
        return "QuickSort";
    }
}
