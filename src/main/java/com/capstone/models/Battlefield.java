package com.capstone.models;

import java.util.*;
import com.capstone.models.troops.*;


public class Battlefield {
    private final int size;
    private String[][] grid;

    public Battlefield(int size) {
        this.size = size;
        grid = new String[size][size];
        clearBattlefield();
    }

    public void clearBattlefield() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = "*";
            }
        }
    }

    public void setInitialPositions(List<Troop> troops) {
        clearBattlefield();
        for (Troop troop : troops) {
            int row = troop.getInitialRow();
            int col = troop.getInitialCol();
            grid[row][col] = String.valueOf(troop.getSymbol());
        }
    }

    public void setFinalPositions(List<Troop> troops) {
        clearBattlefield();
        int index = 0;
        for (Troop troop : troops) {
            int row = index / size;
            int col = index % size;
            grid[row][col] = String.valueOf(troop.getSymbol());
            index++;
        }
    }

    public void printBattlefield() {
        for (int i = 0; i < size; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < size; j++) {
                sb.append(grid[i][j]);
                if (j < size - 1) sb.append("    ");
            }
            System.out.println(sb.toString());
        }
    }
}