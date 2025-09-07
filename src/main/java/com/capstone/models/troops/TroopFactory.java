package com.capstone.models.troops;

import java.util.*;
import com.capstone.cli.ProjectConfig;

public class TroopFactory {

    public static List<Troop> generateTroops(List<Integer> units, String type) {
        if (units == null || units.size() != 5) {
            throw new IllegalArgumentException("Error: El parametro 'u' debe tener exactamente 5 valores (ej: 1,2,5,4,10).");
        }

        List<Troop> troops = new ArrayList<>();

        for (int i = 0; i < units.get(0); i++) troops.add(new Commander());
        for (int i = 0; i < units.get(1); i++) troops.add(new Medic());
        for (int i = 0; i < units.get(2); i++) troops.add(new Tank());
        for (int i = 0; i < units.get(3); i++) troops.add(new Sniper());
        for (int i = 0; i < units.get(4); i++) troops.add(new Infantry());

        return troops;
    }

    public static List<Troop> createTroops(ProjectConfig config) {
        return generateTroops(config.units(), config.type());
    }

    public static void assignRandomPositions(List<Troop> troops, int boardSize) throws Exception {
        // Group troops by type maintaining order
        List<Troop> commanders = new ArrayList<>();
        List<Troop> medics = new ArrayList<>();
        List<Troop> tanks = new ArrayList<>();
        List<Troop> snipers = new ArrayList<>();
        List<Troop> infantry = new ArrayList<>();
        
        for (Troop t : troops) {
            switch (t.getType()) {
                case "Commander": commanders.add(t); break;
                case "Medic": medics.add(t); break;
                case "Tank": tanks.add(t); break;
                case "Sniper": snipers.add(t); break;
                case "Infantry": infantry.add(t); break;
            }
        }
        
        // Divide board into sections for each troop type
        Random rand = new Random();
        Set<String> usedPositions = new HashSet<>();
        
        // Assign positions by type, keeping them somewhat separated
        assignPositionsForTroopType(commanders, boardSize, 0, 2, usedPositions, rand);
        assignPositionsForTroopType(medics, boardSize, 2, 4, usedPositions, rand);
        assignPositionsForTroopType(tanks, boardSize, 4, 6, usedPositions, rand);
        assignPositionsForTroopType(snipers, boardSize, 6, 8, usedPositions, rand);
        assignPositionsForTroopType(infantry, boardSize, 8, boardSize, usedPositions, rand);
    }

    private static void assignPositionsForTroopType(List<Troop> troopList, int boardSize, 
                                                   int startRow, int endRow, 
                                                   Set<String> usedPositions, Random rand) throws Exception {
        if (troopList.isEmpty()) return;
        
        // Ensure we don't go out of bounds
        endRow = Math.min(endRow, boardSize);
        if (startRow >= boardSize) startRow = boardSize - 1;
        
        for (Troop troop : troopList) {
            int row, col;
            String position;
            int attempts = 0;
            
            do {
                // Try preferred rows first, then fallback to any available row
                if (attempts < 100 && startRow < endRow) {
                    row = startRow + rand.nextInt(endRow - startRow);
                } else {
                    row = rand.nextInt(boardSize);
                }
                col = rand.nextInt(boardSize);
                position = row + "," + col;
                attempts++;
                
                if (attempts > 1000) {
                    throw new Exception("Error: No se pudo asignar posición para todas las tropas");
                }
            } while (usedPositions.contains(position));
            
            usedPositions.add(position);
            troop.setInitialRow(row);
            troop.setInitialCol(col);
        }
    }
}