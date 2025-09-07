package com.capstone.engine.sorting;

import java.util.List;
import java.util.ArrayList;
import com.capstone.models.troops.Troop;

public class MergeSort implements ISort {

    @Override
    public List<Troop> sort(List<Troop> troops, String orientation) {
        if (troops.size() <= 1) return new ArrayList<>(troops);
        // For battlefield placement, all orientations use ascending order
        // The battlefield handles the placement direction based on orientation
        List<Troop> sorted = mergeSort(new ArrayList<>(troops), false);
        return sorted;
    }

    private List<Troop> mergeSort(List<Troop> troops, boolean descending) {
        if (troops.size() <= 1) {
            return new ArrayList<>(troops);
        }

        int mid = troops.size() / 2;
        List<Troop> left = new ArrayList<>(troops.subList(0, mid));
        List<Troop> right = new ArrayList<>(troops.subList(mid, troops.size()));

        left = mergeSort(left, descending);
        right = mergeSort(right, descending);

        return merge(left, right, descending);
    }

    private List<Troop> merge(List<Troop> left, List<Troop> right, boolean descending) {
        List<Troop> merged = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            int cmp = left.get(i).compareTo(right.get(j));
            if ((descending && cmp > 0) || (!descending && cmp <= 0)) {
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