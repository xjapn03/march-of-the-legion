package com.capstone.engine.sorting;

import java.util.List;
import com.capstone.models.troops.Troop;
import java.util.ArrayList;

public class BubbleSort implements ISort {

    @Override
    public List<Troop> sort(List<Troop> troops) {
        List<Troop> sorted = new ArrayList<>(troops);
        int n = sorted.size();
        if (n < 2) return sorted;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (sorted.get(j).compareTo(sorted.get(j + 1)) > 0) {
                    Troop temp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, temp);
                }
            }
        }
        return sorted;
    }
}