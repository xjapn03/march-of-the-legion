package com.capstone.engine.sorting;

import java.util.List;
import com.capstone.models.troops.Troop;

public class InsertionSort implements ISort {

    @Override
    public List<Troop> sort(List<Troop> troops) {
        for (int i = 1; i < troops.size(); i++) {
            Troop key = troops.get(i);
            int j = i - 1;

            while (j >= 0 && troops.get(j).getStrength() > key.getStrength()) {
                troops.set(j + 1, troops.get(j));
                j = j - 1;
            }
            troops.set(j + 1, key);
        }
        return troops;
    }
}