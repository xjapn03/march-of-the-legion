package com.capstone.models.troops;

public class Sniper extends Troop {
    public Sniper() {
        super("Sniper", 75, 80, 6);
    }

    @Override
    public char getSymbol() {
        return 'S';
    }
}
