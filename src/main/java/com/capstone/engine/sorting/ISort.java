package com.capstone.engine.sorting;

import java.util.List;
import com.capstone.models.troops.Troop;

public interface ISort {
    List<Troop> sort(List<Troop> troops, String orientation);
}