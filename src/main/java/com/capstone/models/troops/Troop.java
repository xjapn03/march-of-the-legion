package com.capstone.models.troops;

public abstract class Troop implements Comparable<Troop> {
    private final String type;   
    private final int strength;
    private final int health;
    private final int range;
    protected char symbol;

    private int initialRow;
    private int initialCol;

    private String shortName;

    public Troop(String type, int strength, int health, int range) {
        this.type = type;
        this.strength = strength;
        this.health = health;
        this.range = range;
        this.symbol = '?';
    }

    public String getType() {
        return type;
    }

    public int getStrength() {
        return strength;
    }

    public int getHealth() {
        return health;
    }

    public int getRange() {
        return range;
    }

    public int getInitialRow() {
        return initialRow;
    }

    public void setInitialRow(int row) {
        this.initialRow = row;
    }

    public int getInitialCol() {
        return initialCol;
    }

    public void setInitialCol(int col) {
        this.initialCol = col;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public char getSymbol() {
        return symbol;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return String.valueOf(getSymbol());
    }

    @Override
    public int compareTo(Troop other) {
        // Priority order: Commander(1) < Medic(2) < Tank(3) < Sniper(4) < Infantry(5)
        int thisPriority = getTroopPriority();
        int otherPriority = other.getTroopPriority();
        return Integer.compare(thisPriority, otherPriority);
    }

    private int getTroopPriority() {
        switch (this.getType()) {
            case "Commander": return 1;
            case "Medic": return 2;
            case "Tank": return 3;
            case "Sniper": return 4;
            case "Infantry": return 5;
            default: return 6;
        }
    }
}
