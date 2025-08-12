package com.capstone.engine.sorting;

import java.util.List;
import com.capstone.models.troops.Troop;
import java.util.ArrayList;
import java.util.Collections;

public class BubbleSort implements ISort {

    @Override
    public List<Troop> sort(List<Troop> troops, String orientation) {
        boolean descending = "s".equalsIgnoreCase(orientation) || "e".equalsIgnoreCase(orientation);
        List<Troop> sorted = new ArrayList<>(troops);
        int n = sorted.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                int comparison = sorted.get(j).compareTo(sorted.get(j + 1));
                if ((!descending && comparison > 0) || (descending && comparison < 0)) {
                    Collections.swap(sorted, j, j + 1);
                }
            }
        }
        return sorted;
    }
}