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
        Map<String, List<Troop>> troopsByType = new LinkedHashMap<>();
        for (Troop t : troops) {
            troopsByType.computeIfAbsent(t.getType(), k -> new ArrayList<>()).add(t);
        }

        int totalRows = boardSize;
        int currentRow = 0;
        Random rand = new Random();

        for (Map.Entry<String, List<Troop>> entry : troopsByType.entrySet()) {
            List<Troop> troopList = entry.getValue();
            int placed = 0;
            while (placed < troopList.size()) {
                if (currentRow >= totalRows) {
                    throw new Exception("No hay suficientes filas para colocar todas las tropas de tipo " + entry.getKey());
                }
                int troopsInThisRow = Math.min(boardSize, troopList.size() - placed);
                Set<Integer> usedCols = new HashSet<>();
                for (int i = 0; i < troopsInThisRow; i++) {
                    int col;
                    int attempts = 0;
                    do {
                        col = rand.nextInt(boardSize);
                        attempts++;
                        if (attempts > 1000) {
                            throw new Exception("No se pudo asignar posicion sin conflicto para tropas de tipo " + entry.getKey());
                        }
                    } while (usedCols.contains(col));
                    usedCols.add(col);
                    Troop troop = troopList.get(placed);
                    troop.setInitialRow(currentRow);
                    troop.setInitialCol(col);
                    placed++;
                }
                currentRow++;
            }
        }
    }
}