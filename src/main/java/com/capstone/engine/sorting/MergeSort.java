package com.capstone.engine.sorting;

import java.util.List;
import java.util.ArrayList;
import com.capstone.models.troops.Troop;

public class MergeSort implements ISort {

    @Override
    public List<Troop> sort(List<Troop> troops) {
        if (troops.size() <= 1) {
            return new ArrayList<>(troops);
        }

        int mid = troops.size() / 2;
        List<Troop> left = new ArrayList<>(troops.subList(0, mid));
        List<Troop> right = new ArrayList<>(troops.subList(mid, troops.size()));

        left = sort(left);
        right = sort(right);

        return merge(left, right);
    }

    private List<Troop> merge(List<Troop> left, List<Troop> right) {
        List<Troop> merged = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareTo(right.get(j)) <= 0) {
                merged.add(left.get(i++));
            } else {
                merged.add(right.get(j++));
            }
        }

        while (i < left.size()) {
            merged.add(left.get(i++));
        }

        while (j < right.size()) {
            merged.add(right.get(j++));
        }

        return merged;
    }
}