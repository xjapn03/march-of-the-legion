import java.util.List;
import com.capstone.cli.*;
import com.capstone.models.troops.*;
import com.capstone.models.*;
import com.capstone.engine.sorting.*;

public class Troops {
    private static void printLegend() {
        System.out.println("\nLeyenda:");
        System.out.println("• C: Comandante");
        System.out.println("• M: Médico");
        System.out.println("• T: Tanque");
        System.out.println("• S: Sniper");
        System.out.println("• I: Infantería");
        System.out.println("• *: Posición vacía");
    }
    public static void main(String[] args) {
        try {
            CommandLineManager cli = new CommandLineManager();
            ProjectConfig config = cli.parse(args);

            List<Troop> troops = TroopFactory.createTroops(config);

            int fieldSize = config.fieldSize();
            int maxTroops = fieldSize * fieldSize;
            if (troops.size() > maxTroops) {
                System.out.println("ERROR: El número total de tropas (" + troops.size() + ") excede la capacidad del campo de batalla (" + maxTroops + ")");
                return;
            }

            TroopFactory.assignRandomPositions(troops, config.fieldSize());

            Battlefield battlefield = new Battlefield(config.fieldSize());
            battlefield.setInitialPositions(troops);

            System.out.println("Algorithm: [" + config.algorithm() + "]");
            System.out.println("Type: [" + config.type() + "]");
            System.out.println("Orientation: [" + config.orientation() + "]");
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

            System.out.println("\nResumen de Ejecución:");
            System.out.println("Algoritmo: " + config.algorithm());
            System.out.println("Tamaño del campo: " + config.fieldSize() + "x" + config.fieldSize());
            System.out.println("Total de tropas: " + troops.size());
            System.out.printf("Tiempo de ejecución del ordenamiento: %.3f ms\n", elapsedMillis);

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
}