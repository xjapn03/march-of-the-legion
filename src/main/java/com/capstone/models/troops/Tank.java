package com.capstone.models.troops;

public class Tank extends Troop {
    public Tank() {
        super("Tank", 100, 150, 4);
    }

    @Override
    public char getSymbol() {
        return 'T';
    }
}
