package edu.starter;

public class PlayerStandard extends Combatant {
    public PlayerStandard(String name) {
        super(name, 100, 5, false, 5);

    
    }

    @Override
    protected int baseAttack() {
        return 10;
    }
}