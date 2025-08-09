package com.capstone.engine.sorting;

import java.util.List;
import com.capstone.models.troops.Troop;
import java.util.ArrayList;

public class QuickSort implements ISort {

    @Override
    public List<Troop> sort(List<Troop> troops) {
        List<Troop> sorted = new ArrayList<>(troops);
        quickSort(sorted, 0, sorted.size() - 1);
        return sorted;
    }

    private void quickSort(List<Troop> troops, int low, int high) {
        if (low < high) {
            int pi = partition(troops, low, high);
            quickSort(troops, low, pi - 1);
            quickSort(troops, pi + 1, high);
        }
    }

    private int partition(List<Troop> troops, int low, int high) {
        Troop pivot = troops.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (troops.get(j).compareTo(pivot) <= 0) {
                i++;
                swap(troops, i, j);
            }
        }

        swap(troops, i + 1, high);
        return i + 1;
    }

    private void swap(List<Troop> troops, int i, int j) {
        Troop temp = troops.get(i);
        troops.set(i, troops.get(j));
        troops.set(j, temp);
    }
}