package com.capstone.models.troops;

public class Infantry extends Troop {
    public Infantry() {
        super("Infantry", 50, 100, 2);
    }

    @Override
    public char getSymbol() {
        return 'I';
    }
}
