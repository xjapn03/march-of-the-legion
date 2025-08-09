package com.capstone.engine.sorting;

import java.util.List;
import com.capstone.models.troops.Troop;

public class BubbleSort implements ISort {

    @Override
    public List<Troop> sort(List<Troop> troops) {
        if (troops == null || troops.size() < 2) {
            return troops;
        }

        int n = troops.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (troops.get(j).getStrength() > troops.get(j + 1).getStrength()) {
                    Troop temp = troops.get(j);
                    troops.set(j, troops.get(j + 1));
                    troops.set(j + 1, temp);
                }
            }
        }
        return troops;
    }
}
