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
        setFinalPositions(troops, "n");
    }

    public void setFinalPositions(List<Troop> troops, String orientation) {
        clearBattlefield();
        if (orientation == null) orientation = "n";
        int n = size;
        int index = 0;

        for (int i = 0; i < n && index < troops.size(); i++) {
            for (int j = 0; j < n && index < troops.size(); j++) {
                int row = i, col = j;
                
                switch (orientation.toLowerCase()) {
                    case "s":
                        row = n - 1 - i;
                        col = n - 1 - j;
                        break;
                    case "e":
                        if (i % 2 == 0) {
                            col = j;
                        } else {
                            col = n - 1 - j;
                        }
                        break;
                    case "w":
                        if (i % 2 == 1) {
                            col = n - 1 - j;
                        }
                        break;
                    case "n":
                    default:
                        break;
                }

                if (row >= 0 && row < n && col >= 0 && col < n) {
                    grid[row][col] = String.valueOf(troops.get(index).getSymbol());
                    index++;
                }
            }
        }
    }

    public void printBattlefield() {
        printBattlefield("n");
    }

    public void printBattlefield(String orientation) {
        if (orientation == null) orientation = "n";
        
        for (int i = 0; i < size; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < size; j++) {
                int displayRow = i;
                int displayCol = j;
                
                switch (orientation.toLowerCase()) {
                    case "s":
                        displayRow = size - 1 - i;
                        break;
                    case "e":
                        displayCol = size - 1 - j;
                        break;
                    case "w":
                    case "n":
                    default:
                        break;
                }
                
                if (displayRow >= 0 && displayRow < size && displayCol >= 0 && displayCol < size) {
                    sb.append(grid[displayRow][displayCol]);
                } else {
                    sb.append("*");
                }
                
                if (j < size - 1) sb.append("    ");
            }
            System.out.println(sb.toString());
        }
    }
}