package com.capstone.engine.sorting;

public class SortFactory {
    public static ISort getSorter(String algorithm) {
        switch (algorithm) {
            case "b": return new BubbleSort();
            case "i": return new InsertionSort();
            case "m": return new MergeSort();
            case "q": return new QuickSort();
            default: throw new IllegalArgumentException("Algoritmo no soportado: " + algorithm);
        }
    }
}