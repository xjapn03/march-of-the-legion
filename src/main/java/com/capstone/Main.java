package com.capstone;
import java.util.List;
import com.capstone.cli.*;
import com.capstone.models.troops.*;
import com.capstone.models.*;
import com.capstone.engine.sorting.*;

public class Main {
    public static void main(String[] args) {
        try {
            CommandLineManager cli = new CommandLineManager();
            ProjectConfig config = cli.parse(args);

            List<Troop> troops = TroopFactory.createTroops(config);

            TroopFactory.assignRandomPositions(troops, config.fieldSize());

            Battlefield battlefield = new Battlefield(config.fieldSize());
            battlefield.setInitialPositions(troops);

            System.out.println("Algorithm: [" + config.algorithm() + "]");
            System.out.println("Type: [" + config.type() + "]");
            System.out.println("Troops: [" + troops.size() + "]");
            System.out.println("Battlefield: [" + config.fieldSize() + " x " + config.fieldSize() + "]");
            System.out.println();
            System.out.println("Initial Position:\n");
            battlefield.printBattlefield();

            ISort sorter = SortFactory.getSorter(config.algorithm());
            List<Troop> sortedTroops = sorter.sort(troops);

            battlefield.setFinalPositions(sortedTroops);
            System.out.println();
            System.out.println("Final Position:\n");
            battlefield.printBattlefield();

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