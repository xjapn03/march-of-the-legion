package com.capstone.engine.sorting;

import java.util.List;
import com.capstone.models.troops.Troop;
import java.util.ArrayList;

public class InsertionSort implements ISort {

    @Override
    public List<Troop> sort(List<Troop> troops, String orientation) {
        boolean descending = "s".equalsIgnoreCase(orientation) || "e".equalsIgnoreCase(orientation);
        List<Troop> sorted = new ArrayList<>(troops);
        int n = sorted.size();
        for (int i = 1; i < n; ++i) {
            Troop key = sorted.get(i);
            int j = i - 1;
            while (j >= 0 && (descending ? 
                    sorted.get(j).compareTo(key) < 0 : 
                    sorted.get(j).compareTo(key) > 0)) {
                sorted.set(j + 1, sorted.get(j));
                j--;
            }
            sorted.set(j + 1, key);
        }
        return sorted;
    }
}