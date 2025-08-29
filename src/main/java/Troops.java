import java.util.*;
import com.capstone.cli.*;
import com.capstone.models.troops.*;
import com.capstone.models.*;
import com.capstone.engine.sorting.*;

public class Troops {
    private static void printLegend() {
        System.out.println("\nLegend:");
        System.out.println("C: Commander");
        System.out.println("M: Medic");
        System.out.println("T: Tank");
        System.out.println("S: Sniper");
        System.out.println("I: Infantry");
        System.out.println("*: Empty position");
    }
    public static void main(String[] args) {
        try {
            CommandLineManager cli = new CommandLineManager();
            ProjectConfig config = cli.parse(args);

            Map<String, String> algorithmNames = new HashMap<>();
            algorithmNames.put("s", "Selection sort");
            algorithmNames.put("b", "Bubble sort");
            algorithmNames.put("i", "Insertion sort");
            algorithmNames.put("m", "Merge sort");
            algorithmNames.put("q", "Quick sort");
            algorithmNames.put("h", "Heap sort");
            algorithmNames.put("c", "Counting sort");
            algorithmNames.put("r", "Radix sort");

            Map<String, String> typeNames = new HashMap<>();
            typeNames.put("n", "Number");
            typeNames.put("c", "Character");

            Map<String, String> orientationNames = new HashMap<>();
            orientationNames.put("n", "Norte");
            orientationNames.put("s", "Sud");
            orientationNames.put("e", "Este");
            orientationNames.put("w", "Oeste");

            List<Troop> troops = TroopFactory.createTroops(config);

            int fieldSize = config.fieldSize();
            int maxTroops = fieldSize * fieldSize;
            if (troops.size() > maxTroops) {
                System.out.println("ERROR: El numero total de tropas (" + troops.size() + ") excede la capacidad del campo de batalla (" + maxTroops + ")");
                return;
            }

            if (config.type().equalsIgnoreCase("c")) {
                char[] chars = getTroopChars(troops);
                for (int i = 0; i < troops.size(); i++) {
                    troops.get(i).setSymbol(chars[i]);
                }
            } else if (config.type().equalsIgnoreCase("n")) {
                int[] nums = getTroopNumbers(troops);
                for (int i = 0; i < troops.size(); i++) {
                    troops.get(i).setSymbol((char) (nums[i] + '0'));
                }
            }

            TroopFactory.assignRandomPositions(troops, config.fieldSize());

            Battlefield battlefield = new Battlefield(config.fieldSize());
            battlefield.setInitialPositions(troops);

            System.out.println("Algorithm: [" + algorithmNames.getOrDefault(config.algorithm(), config.algorithm()) + "]");
            System.out.println("Type: [" + typeNames.getOrDefault(config.type(), config.type()) + "]");
            System.out.println("Orientation: [" + orientationNames.getOrDefault(config.orientation(), config.orientation()) + "]");
            System.out.println("Troops: [" + troops.size() + "]");
            System.out.println("Battlefield: [" + config.fieldSize() + " x " + config.fieldSize() + "]");
            System.out.println();
            System.out.println("Initial Position:\n");
            battlefield.printBattlefield(config.orientation());
            printLegend();

            ISort sorter = SortFactory.getSorter(config.algorithm());

            long startTime = System.nanoTime();
            List<Troop> sortedTroops = sorter.sort(troops, config.orientation());
            long endTime = System.nanoTime();
            double elapsedMillis = (endTime - startTime) / 1_000_000.0;

            battlefield.setFinalPositions(sortedTroops, config.orientation());
            System.out.println();
            System.out.println("Final Position:\n");
            battlefield.printBattlefield(config.orientation());
            printLegend();

            System.out.println("\nResumen de Ejecucion:");
            System.out.println("Algoritmo: " + algorithmNames.getOrDefault(config.algorithm(), config.algorithm()));
            System.out.println("Tamaño del campo: " + config.fieldSize() + "x" + config.fieldSize());
            System.out.println("Total de tropas: " + troops.size());
            System.out.printf("Tiempo de ejecucion del ordenamiento: %.3f ms\n", elapsedMillis);

        } catch (IllegalArgumentException e) {
            System.out.println("Algorithm: [Invalid]");
            System.out.println("Type: [Invalid]");
            System.out.println("Troops: [Invalid]");
            System.out.println();
            System.out.println("Valores Invalidos");
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        }
    }

    private static char[] getTroopChars(List<Troop> troops) {
        char[] chars = new char[troops.size()];
        for (int i = 0; i < troops.size(); i++) {
            Troop troop = troops.get(i);
            switch (troop.getType()) {
                case "Commander":
                    chars[i] = 'C';
                    break;
                case "Medic":
                    chars[i] = 'M';
                    break;
                case "Tank":
                    chars[i] = 'T';
                    break;
                case "Sniper":
                    chars[i] = 'S';
                    break;
                case "Infantry":
                    chars[i] = 'I';
                    break;
                default:
                    chars[i] = '?';
            }
            troop.setSymbol(chars[i]);
        }
        return chars;
    }

    private static int[] getTroopNumbers(List<Troop> troops) {
        int[] nums = new int[troops.size()];
        for (int i = 0; i < troops.size(); i++) {
            Troop troop = troops.get(i);
            switch (troop.getType()) {
                case "Commander":
                    nums[i] = 1;
                    break;
                case "Medic":
                    nums[i] = 2;
                    break;
                case "Tank":
                    nums[i] = 3;
                    break;
                case "Sniper":
                    nums[i] = 4;
                    break;
                case "Infantry":
                    nums[i] = 5;
                    break;
                default:
                    nums[i] = 0;
            }
        }
        return nums;
    }
}