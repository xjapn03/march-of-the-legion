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
        orientation = orientation.toLowerCase();
        int n = size;
        
        // Group troops by type maintaining sorted order
        Map<String, List<Troop>> troopsByType = new LinkedHashMap<>();
        for (Troop troop : troops) {
            troopsByType.computeIfAbsent(troop.getType(), k -> new ArrayList<>()).add(troop);
        }
        
        // Place troops according to orientation
        if (orientation.equals("s")) { // South orientation: Start from top, each type gets its own row
            int currentRow = 0;
            for (Map.Entry<String, List<Troop>> entry : troopsByType.entrySet()) {
                List<Troop> typetroops = entry.getValue();
                int col = 0;
                for (Troop troop : typetroops) {
                    if (currentRow < n && col < n) {
                        grid[currentRow][col] = String.valueOf(troop.getSymbol());
                        col++;
                    }
                }
                currentRow++;
                if (currentRow >= n) break;
            }
        } 
        else if (orientation.equals("n")) { // North orientation: Start from bottom, each type gets its own row
            int currentRow = n - 1;
            for (Map.Entry<String, List<Troop>> entry : troopsByType.entrySet()) {
                List<Troop> typetroops = entry.getValue();
                int col = 0;
                for (Troop troop : typetroops) {
                    if (currentRow >= 0 && col < n) {
                        grid[currentRow][col] = String.valueOf(troop.getSymbol());
                        col++;
                    }
                }
                currentRow--;
                if (currentRow < 0) break;
            }
        }
        else if (orientation.equals("e")) { // East orientation: Start from left, each type gets its own column
            int currentCol = 0;
            for (Map.Entry<String, List<Troop>> entry : troopsByType.entrySet()) {
                List<Troop> typetroops = entry.getValue();
                int row = 0;
                for (Troop troop : typetroops) {
                    if (row < n && currentCol < n) {
                        grid[row][currentCol] = String.valueOf(troop.getSymbol());
                        row++;
                    }
                }
                currentCol++;
                if (currentCol >= n) break;
            }
        }
        else if (orientation.equals("w")) { // West orientation: Start from right, each type gets its own column
            int currentCol = n - 1;
            for (Map.Entry<String, List<Troop>> entry : troopsByType.entrySet()) {
                List<Troop> typetroops = entry.getValue();
                int row = 0;
                for (Troop troop : typetroops) {
                    if (row < n && currentCol >= 0) {
                        grid[row][currentCol] = String.valueOf(troop.getSymbol());
                        row++;
                    }
                }
                currentCol--;
                if (currentCol < 0) break;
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
                
                // Only apply transformations for specific orientations that need visual rotation
                switch (orientation.toLowerCase()) {
                    case "e":
                        displayCol = size - 1 - j;
                        break;
                    case "w":
                        displayCol = size - 1 - j;
                        break;
                    case "s":
                    case "n":
                    default:
                        // For north and south orientations, show the grid as-is
                        // The troops are already placed in the correct positions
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