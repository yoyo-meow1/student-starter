package edu.starter;

public class PlayerGuardian extends Combatant {
    public PlayerGuardian(String name) {
        super(name, 130, 5, false,7);
    }
    protected int baseAttack(){
        return 8;
    }
}