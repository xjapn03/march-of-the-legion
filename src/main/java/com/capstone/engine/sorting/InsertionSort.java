package com.capstone.engine.sorting;

import java.util.List;
import com.capstone.models.troops.Troop;
import java.util.ArrayList;

public class InsertionSort implements ISort {

    @Override
    public List<Troop> sort(List<Troop> troops, String orientation) {
        // For battlefield placement, all orientations use ascending order
        // The battlefield handles the placement direction based on orientation
        List<Troop> sorted = new ArrayList<>(troops);
        int n = sorted.size();
        for (int i = 1; i < n; ++i) {
            Troop key = sorted.get(i);
            int j = i - 1;
            while (j >= 0 && sorted.get(j).compareTo(key) > 0) {
                sorted.set(j + 1, sorted.get(j));
                j--;
            }
            sorted.set(j + 1, key);
        }
        return sorted;
    }
}