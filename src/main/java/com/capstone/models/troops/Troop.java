package com.capstone.models.troops;

public abstract class Troop {
    private final String type;   
    private final int strength;
    private final int health;
    private final int range;

    private int initialRow;
    private int initialCol;

    private String shortName;

    public Troop(String type, int strength, int health, int range) {
        this.type = type;
        this.strength = strength;
        this.health = health;
        this.range = range;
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

    public abstract char getSymbol();

    @Override
    public String toString() {
        return getSymbol() + "";
    }
}