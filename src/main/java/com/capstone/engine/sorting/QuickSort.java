package com.capstone.engine.sorting;

import java.util.List;
import com.capstone.models.troops.Troop;
import java.util.ArrayList;

public class QuickSort implements ISort {

    @Override
    public List<Troop> sort(List<Troop> troops, String orientation) {
        // For battlefield placement, all orientations use ascending order
        // The battlefield handles the placement direction based on orientation
        List<Troop> sorted = new ArrayList<>(troops);
        quickSort(sorted, 0, sorted.size() - 1, false);
        return sorted;
    }

    private void quickSort(List<Troop> troops, int low, int high, boolean descending) {
        if (low < high) {
            int pi = partition(troops, low, high, descending);
            quickSort(troops, low, pi - 1, descending);
            quickSort(troops, pi + 1, high, descending);
        }
    }

    private int partition(List<Troop> troops, int low, int high, boolean descending) {
        Troop pivot = troops.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            int cmp = troops.get(j).compareTo(pivot);
            if ((descending && cmp > 0) || (!descending && cmp <= 0)) {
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