package com.capstone.cli;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommandLineManager {

    private static final List<String> VALID_ALGORITHMS = Arrays.asList("s", "b", "i", "m", "q", "h", "c", "r");
    private static final List<String> VALID_TYPES = Arrays.asList("n", "c");
    private static final List<String> VALID_ORIENTATIONS = Arrays.asList("n", "s", "e", "w");

    public ProjectConfig parse(String[] args) {
        if (args == null || args.length == 0) {
            throw new IllegalArgumentException("Error: No se proporcionaron argumentos.");
        }

        Map<String, String> argumentsMap = new HashMap<>();
        for (String arg : args) {
            String[] parts = arg.split("=", 2);
            if (parts.length == 2) {
                String key = parts[0].toLowerCase();
                String value = parts[1].toLowerCase();
                argumentsMap.put(key, value);
            }
        }

        String algorithm = validateAndGetAlgorithm(argumentsMap.get("a"));
        String type = validateAndGetType(argumentsMap.get("t"));
        String orientation = validateAndGetOrientation(argumentsMap.get("o"));
        List<Integer> units = validateAndGetUnits(argumentsMap.get("u"));
        int fieldSize = validateAndGetFieldSize(argumentsMap.get("f"));

        return new ProjectConfig(algorithm, type, orientation, units, fieldSize);
    }

    private String validateAndGetAlgorithm(String value) {
        if (value == null || !VALID_ALGORITHMS.contains(value)) {
            throw new IllegalArgumentException("Error: El valor del parametro 'a' Algoritmo es invalido. Valores permitidos: " + VALID_ALGORITHMS);
        }
        return value;
    }

    private String validateAndGetType(String value) {
        if (value == null || !VALID_TYPES.contains(value)) {
            throw new IllegalArgumentException("Error: El valor del parámetro 't' Tipo es invalido. Valores permitidos: " + VALID_TYPES);
        }
        return value;
    }

    private String validateAndGetOrientation(String value) {
        if (value == null) {
            return "n";
        }
        if (!VALID_ORIENTATIONS.contains(value)) {
            throw new IllegalArgumentException("Error: El valor del parametro 'o' Orientación es invalido. Valores permitidos: " + VALID_ORIENTATIONS);
        }
        return value;
    }

    private int validateAndGetFieldSize(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Error: Falta el parametro 'f' Tamaño del campo.");
        }
        try {
            int size = Integer.parseInt(value);
            if (size < 5 || size > 1000) {
                throw new IllegalArgumentException("Error: El tamaño del campo 'f' debe ser un numero entre 5 y 1000.");
            }
            return size;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Error: El valor del parametro 'f' debe ser un entero.");
        }
    }

    private List<Integer> validateAndGetUnits(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Falta el parametro 'u' Unidades o esta vacio.");
        }

        List<Integer> unitList = new ArrayList<>();
        String[] parts = value.split(",");
        for (String part : parts) {
            try {
                unitList.add(Integer.parseInt(part.trim()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Error: El parametro 'u' debe ser una lista de enteros separados por comas (ej: 1,2,5,10).");
            }
        }
        return unitList;
    }


}
