package com.capstone.models.troops;

public class Commander extends Troop {
    public Commander() {
        super("Commander", 90, 120, 5);
    }

    @Override
    public char getSymbol() {
        return 'C';
    }
}
