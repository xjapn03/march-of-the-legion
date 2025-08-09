package com.capstone.models.troops;

import java.util.*;
import com.capstone.cli.ProjectConfig;

public class TroopFactory {

    public static List<Troop> generateTroops(List<Integer> units, String type) {
        if (units == null || units.size() != 5) {
            throw new IllegalArgumentException("Error: El parametro 'u' debe tener exactamente 5 valores (ej: 2,3,4,1,2).");
        }

        List<Troop> troops = new ArrayList<>();

        for (int i = 0; i < units.get(0); i++) troops.add(new Commander());
        for (int i = 0; i < units.get(1); i++) troops.add(new Medic());
        for (int i = 0; i < units.get(2); i++) troops.add(new Infantry());
        for (int i = 0; i < units.get(3); i++) troops.add(new Sniper());
        for (int i = 0; i < units.get(4); i++) troops.add(new Tank());

        if ("n".equalsIgnoreCase(type)) {
            char current = '1';
            for (int i = 0; i < troops.size(); i++) {
                Troop original = troops.get(i);
                troops.set(i, overrideSymbol(original, current++));
            }
        }

        return troops;
    }

    private static Troop overrideSymbol(Troop original, char customSymbol) {
        return new Troop(
                original.getType(),
                original.getStrength(),
                original.getHealth(),
                original.getRange()
        ) {
            @Override
            public char getSymbol() {
                return customSymbol;
            }
        };
    }

    public static List<Troop> createTroops(ProjectConfig config) {
        return generateTroops(config.units(), config.type());
    }

    public static void assignRandomPositions(List<Troop> troops, int boardSize) throws Exception {
        Map<String, List<Troop>> troopsByType = new LinkedHashMap<>();
        for (Troop t : troops) {
            troopsByType.computeIfAbsent(t.getType(), k -> new ArrayList<>()).add(t);
        }

        if (troopsByType.size() > boardSize) {
            throw new Exception("No hay suficientes filas para colocar tropas sin mezclar tipos.");
        }

        int currentRow = 0;
        Random rand = new Random();

        for (Map.Entry<String, List<Troop>> entry : troopsByType.entrySet()) {
            List<Troop> troopList = entry.getValue();

            if (troopList.size() > boardSize) {
                throw new Exception("No hay suficiente espacio en la fila para todas las tropas de tipo " + entry.getKey());
            }

            Set<Integer> usedCols = new HashSet<>();

            for (Troop troop : troopList) {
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

                troop.setInitialRow(currentRow);
                troop.setInitialCol(col);
            }

            currentRow++;
        }
    }
}