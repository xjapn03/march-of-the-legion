package com.capstone.models.troops;

public class Medic extends Troop {
    public Medic() {
        super("Medic", 30, 100, 3);
    }

    @Override
    public char getSymbol() {
        return 'M';
    }
}
