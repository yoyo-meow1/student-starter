package edu.starter;

public class PlayerStriker extends Combatant {
    public PlayerStriker(String name) {
        super(name, 80, 5, false, 5);
    }

    protected int baseAttack(){
        return 12;
    }
}